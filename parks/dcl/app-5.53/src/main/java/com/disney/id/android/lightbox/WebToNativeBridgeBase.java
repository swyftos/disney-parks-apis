package com.disney.id.android.lightbox;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.id.android.BiometricSupport;
import com.disney.id.android.Guest;
import com.disney.id.android.NewslettersResult;
import com.disney.id.android.OptionalConfigs;
import com.disney.id.android.SCALPController;
import com.disney.id.android.SWID;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.localdata.LocalStorage;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.EventAction;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.tracker.Tracker;
import com.disney.id.android.utils.GsonUtils;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: WebToNativeBridgeBase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b&\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 ¦\u00012\u00020\u0001:\u0002¦\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\fJ7\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u000eJ\u0015\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\fJ\u0015\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b!\u0010\fJ\u0015\u0010\"\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\"\u0010\fJ\u0015\u0010#\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b#\u0010\fJ\r\u0010$\u001a\u00020\n¢\u0006\u0004\b$\u0010\u000eJ\u001d\u0010'\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u001d¢\u0006\u0004\b'\u0010(J%\u0010)\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b)\u0010*J\u001d\u0010-\u001a\u00020\n2\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\b¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\n¢\u0006\u0004\b/\u0010\u000eJ\r\u00100\u001a\u00020\n¢\u0006\u0004\b0\u0010\u000eJ\r\u00101\u001a\u00020\n¢\u0006\u0004\b1\u0010\u000eJ\r\u00102\u001a\u00020\n¢\u0006\u0004\b2\u0010\u000eJ\u001f\u00105\u001a\u00020\n2\u0006\u00103\u001a\u00020\b2\b\b\u0002\u00104\u001a\u00020\u001d¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b7\u0010\fJ\u0017\u00109\u001a\u00020\n2\b\u00108\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b9\u0010\fJ\u001d\u0010;\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010:\u001a\u00020\b¢\u0006\u0004\b;\u0010.J\r\u0010<\u001a\u00020\n¢\u0006\u0004\b<\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010=R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010>R\"\u0010?\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010 R2\u0010E\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010L\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR$\u0010R\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010\fR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020\b0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\"\u0010[\u001a\u00020Z8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010b\u001a\u00020a8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010i\u001a\u00020h8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010p\u001a\u00020o8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010w\u001a\u00020v8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R&\u0010~\u001a\u00020}8\u0000@\u0000X\u0081.¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R*\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R,\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R,\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R \u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0013\u0010\u009f\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010BR\u0013\u0010¡\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b \u0001\u0010BR\u0013\u0010£\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b¢\u0001\u0010BR\u0013\u0010¥\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b¤\u0001\u0010B¨\u0006§\u0001"}, d2 = {"Lcom/disney/id/android/lightbox/WebToNativeBridgeBase;", "", "Lcom/disney/id/android/lightbox/LightboxWebView;", "webView", "Lcom/disney/id/android/lightbox/JavascriptExecutor;", "javascriptExecutor", "<init>", "(Lcom/disney/id/android/lightbox/LightboxWebView;Lcom/disney/id/android/lightbox/JavascriptExecutor;)V", "", "conversationId", "", "startLaunchTimer", "(Ljava/lang/String;)V", "bridgeInjected", "()V", "clearLighboxEvents", "event", "addLightboxEvent", "Lcom/disney/id/android/lightbox/LightboxWebView$LightboxPage;", "page", "Lcom/disney/id/android/tracker/OneIDTrackerEvent;", "eventIdNameConversationId", "eventIdNameTransactionId", "bundleVersion", "showPage", "(Lcom/disney/id/android/lightbox/LightboxWebView$LightboxPage;Lcom/disney/id/android/tracker/OneIDTrackerEvent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "bridgeReady", "jsonBody", "getConfig", "", "show", "showLoader", "(Z)V", "getData", "setData", "clearData", "close", "showCloseButton", "stopCloseEvent", "setCloseBehavior", "(ZZ)V", "sendLogs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", Constants.BRAZE_WEBVIEW_URL_EXTRA, "options", "openUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "logout", "loginSuccess", "reauthSuccess", "createSuccess", Guest.DATA, "deleted", "updateSuccess", "(Ljava/lang/String;Z)V", "optInSuccess", "status", "emailVerificationComplete", "stateKeyToUse", "biometricCheck", "cancelLaunchTimer", "Lcom/disney/id/android/lightbox/LightboxWebView;", "Lcom/disney/id/android/lightbox/JavascriptExecutor;", "accountDeleted", "Z", "getAccountDeleted", "()Z", "setAccountDeleted", "", "updateProfileDelta", "Ljava/util/Map;", "getUpdateProfileDelta", "()Ljava/util/Map;", "setUpdateProfileDelta", "(Ljava/util/Map;)V", "Lcom/disney/id/android/NewslettersResult;", "newslettersResult", "Lcom/disney/id/android/NewslettersResult;", "getNewslettersResult", "()Lcom/disney/id/android/NewslettersResult;", "setNewslettersResult", "(Lcom/disney/id/android/NewslettersResult;)V", "emailVerificationErrorCode", "Ljava/lang/String;", "getEmailVerificationErrorCode", "()Ljava/lang/String;", "setEmailVerificationErrorCode", "", "currentLightboxEvents", "Ljava/util/List;", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Landroid/content/Context;", "appContext", "Landroid/content/Context;", "getAppContext$OneID_release", "()Landroid/content/Context;", "setAppContext$OneID_release", "(Landroid/content/Context;)V", "Lcom/disney/id/android/tracker/Tracker;", "tracker", "Lcom/disney/id/android/tracker/Tracker;", "getTracker$OneID_release", "()Lcom/disney/id/android/tracker/Tracker;", "setTracker$OneID_release", "(Lcom/disney/id/android/tracker/Tracker;)V", "Lcom/disney/id/android/localdata/LocalStorage;", "storage", "Lcom/disney/id/android/localdata/LocalStorage;", "getStorage$OneID_release", "()Lcom/disney/id/android/localdata/LocalStorage;", "setStorage$OneID_release", "(Lcom/disney/id/android/localdata/LocalStorage;)V", "Lcom/disney/id/android/SWID;", "swid", "Lcom/disney/id/android/SWID;", "getSwid$OneID_release", "()Lcom/disney/id/android/SWID;", "setSwid$OneID_release", "(Lcom/disney/id/android/SWID;)V", "Lcom/disney/id/android/BiometricSupport;", "biometrics", "Lcom/disney/id/android/BiometricSupport;", "getBiometrics$OneID_release", "()Lcom/disney/id/android/BiometricSupport;", "setBiometrics$OneID_release", "(Lcom/disney/id/android/BiometricSupport;)V", "Lcom/disney/id/android/SCALPController;", "scalpController", "Lcom/disney/id/android/SCALPController;", "getScalpController$OneID_release", "()Lcom/disney/id/android/SCALPController;", "setScalpController$OneID_release", "(Lcom/disney/id/android/SCALPController;)V", "Landroid/os/Handler;", "timeoutHandler", "Landroid/os/Handler;", "getTimeoutHandler$OneID_release", "()Landroid/os/Handler;", "setTimeoutHandler$OneID_release", "(Landroid/os/Handler;)V", "Ljava/lang/Runnable;", "timeoutRunnable", "Ljava/lang/Runnable;", "getTimeoutRunnable$OneID_release", "()Ljava/lang/Runnable;", "setTimeoutRunnable$OneID_release", "(Ljava/lang/Runnable;)V", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "getGson$OneID_release", "()Lcom/google/gson/Gson;", "getSuccessful", "successful", "getAccountCreated", "accountCreated", "getDidReauth", "didReauth", "getDidLogout", "didLogout", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nWebToNativeBridgeBase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebToNativeBridgeBase.kt\ncom/disney/id/android/lightbox/WebToNativeBridgeBase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,574:1\n1855#2,2:575\n1855#2,2:579\n215#3,2:577\n*S KotlinDebug\n*F\n+ 1 WebToNativeBridgeBase.kt\ncom/disney/id/android/lightbox/WebToNativeBridgeBase\n*L\n228#1:575,2\n356#1:579,2\n249#1:577,2\n*E\n"})
public final class WebToNativeBridgeBase {
    private static final String TAG = WebToNativeBridgeBase.class.getSimpleName();
    private boolean accountDeleted;

    @Inject
    public Context appContext;

    @Inject
    public BiometricSupport biometrics;
    private final List<String> currentLightboxEvents;
    private String emailVerificationErrorCode;
    private final Gson gson;
    private final JavascriptExecutor javascriptExecutor;

    @Inject
    public Logger logger;
    private NewslettersResult newslettersResult;

    @Inject
    public SCALPController scalpController;

    @Inject
    public LocalStorage storage;

    @Inject
    public SWID swid;
    private Handler timeoutHandler;
    private Runnable timeoutRunnable;

    @Inject
    public Tracker tracker;
    private Map<String, ? extends Object> updateProfileDelta;
    private final LightboxWebView webView;

    public WebToNativeBridgeBase(LightboxWebView lightboxWebView, JavascriptExecutor javascriptExecutor) {
        Intrinsics.checkNotNullParameter(lightboxWebView, "webView");
        Intrinsics.checkNotNullParameter(javascriptExecutor, "javascriptExecutor");
        this.webView = lightboxWebView;
        this.javascriptExecutor = javascriptExecutor;
        this.currentLightboxEvents = new ArrayList();
        OneIDDagger.getComponent().inject(this);
        this.timeoutHandler = new Handler(Looper.getMainLooper());
        this.gson = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
    }

    public final boolean getAccountDeleted() {
        return this.accountDeleted;
    }

    public final Map<String, Object> getUpdateProfileDelta() {
        return this.updateProfileDelta;
    }

    public final NewslettersResult getNewslettersResult() {
        return this.newslettersResult;
    }

    public final void setNewslettersResult(NewslettersResult newslettersResult) {
        this.newslettersResult = newslettersResult;
    }

    public final String getEmailVerificationErrorCode() {
        return this.emailVerificationErrorCode;
    }

    public final boolean getSuccessful() {
        return this.currentLightboxEvents.contains("email-verification") || this.currentLightboxEvents.contains("login-success") || this.currentLightboxEvents.contains("register-success") || this.currentLightboxEvents.contains("update-profile-success") || this.currentLightboxEvents.contains("reauth-success") || this.currentLightboxEvents.contains("marketing-opt-in-success");
    }

    public final boolean getAccountCreated() {
        return this.currentLightboxEvents.contains("register-success");
    }

    public final boolean getDidReauth() {
        return this.currentLightboxEvents.contains("reauth-success");
    }

    public final boolean getDidLogout() {
        return this.currentLightboxEvents.contains("logout");
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    public final Context getAppContext$OneID_release() {
        Context context = this.appContext;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appContext");
        return null;
    }

    public final Tracker getTracker$OneID_release() {
        Tracker tracker = this.tracker;
        if (tracker != null) {
            return tracker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tracker");
        return null;
    }

    public final LocalStorage getStorage$OneID_release() {
        LocalStorage localStorage = this.storage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("storage");
        return null;
    }

    public final SWID getSwid$OneID_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    public final BiometricSupport getBiometrics$OneID_release() {
        BiometricSupport biometricSupport = this.biometrics;
        if (biometricSupport != null) {
            return biometricSupport;
        }
        Intrinsics.throwUninitializedPropertyAccessException("biometrics");
        return null;
    }

    public final SCALPController getScalpController$OneID_release() {
        SCALPController sCALPController = this.scalpController;
        if (sCALPController != null) {
            return sCALPController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scalpController");
        return null;
    }

    public final void bridgeInjected() {
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS -> Web // notifyBridgeInjected", null, 4, null);
        this.javascriptExecutor.executeJavascript("document.dispatchEvent(new CustomEvent('didMobileBridgeInjected'));");
    }

    public final void clearLighboxEvents() {
        this.currentLightboxEvents.clear();
    }

    public final void addLightboxEvent(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.currentLightboxEvents.add(event);
    }

    public final void showPage(LightboxWebView.LightboxPage page, OneIDTrackerEvent event, String eventIdNameConversationId, String eventIdNameTransactionId, String bundleVersion) throws JSONException {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(eventIdNameConversationId, "eventIdNameConversationId");
        Intrinsics.checkNotNullParameter(eventIdNameTransactionId, "eventIdNameTransactionId");
        Intrinsics.checkNotNullParameter(bundleVersion, "bundleVersion");
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS -> Web // showPage // " + page.getPageName(), null, 4, null);
        cancelLaunchTimer();
        if (page.shouldTrackTimeout()) {
            startLaunchTimer(event != null ? event.getConversationId$OneID_release() : null);
        }
        JSONObject inputData = page.getInputData();
        if (inputData == null) {
            inputData = new JSONObject();
        }
        OptionalConfigs optionalConfigs = page.getOptionalConfigs();
        inputData.put("optionalConfigs", optionalConfigs != null ? optionalConfigs.toJSON$OneID_release() : null);
        if (event != null) {
            inputData.put(eventIdNameConversationId, event.getConversationId$OneID_release());
            inputData.put(eventIdNameTransactionId, event.getTransactionId$OneID_release());
        }
        String string = JSONObjectInstrumentation.toString(inputData);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.javascriptExecutor.executeJavascript("didNativeToWeb.showPage('" + page.getPageName() + "', " + string + ")");
        if (!Intrinsics.areEqual(bundleVersion, "v2") || event == null) {
            return;
        }
        event.stopTiming$OneID_release();
    }

    /* JADX INFO: renamed from: getGson$OneID_release, reason: from getter */
    public final Gson getGson() {
        return this.gson;
    }

    public final void bridgeReady() {
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS <- Web // bridgeReady()", null, 4, null);
        this.webView.setLightboxReady(true);
        this.webView.setStarterPage();
    }

    public final void getConfig(String jsonBody) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS <- Web // getConfig // " + jsonBody, null, 4, null);
        Gson gson = this.gson;
        BridgeMessage bridgeMessage = (BridgeMessage) (gson == null ? gson.fromJson(jsonBody, BridgeMessage.class) : GsonInstrumentation.fromJson(gson, jsonBody, BridgeMessage.class));
        Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 3, null);
        LightboxConfig lightboxConfig = new LightboxConfig(getAppContext$OneID_release());
        bridgeMessage.executeCallback(this.javascriptExecutor, gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.toJson(lightboxConfig) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, lightboxConfig));
    }

    public final void showLoader(final boolean show) {
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS <- Web // showLoader // " + show, null, 4, null);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.id.android.lightbox.WebToNativeBridgeBase$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                WebToNativeBridgeBase.showLoader$lambda$1(show, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLoader$lambda$1(boolean z, WebToNativeBridgeBase webToNativeBridgeBase) {
        Intrinsics.checkNotNullParameter(webToNativeBridgeBase, "this$0");
        if (z) {
            LightboxWebView.WebViewHolder holder = webToNativeBridgeBase.webView.getHolder();
            if (holder != null) {
                holder.showLoader();
                return;
            }
            return;
        }
        LightboxWebView.WebViewHolder holder2 = webToNativeBridgeBase.webView.getHolder();
        if (holder2 != null) {
            holder2.hideLoader();
        }
    }

    public final void getData(String jsonBody) {
        Object jSONObject;
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS <- Web // getData // " + jsonBody, null, 4, null);
        Gson gson = this.gson;
        BridgeMessage bridgeMessage = (BridgeMessage) (gson == null ? gson.fromJson(jsonBody, BridgeMessage.class) : GsonInstrumentation.fromJson(gson, jsonBody, BridgeMessage.class));
        List<String> keys$OneID_release = bridgeMessage.getKeys$OneID_release();
        ArrayList arrayList = new ArrayList();
        if (keys$OneID_release != null) {
            for (String str2 : keys$OneID_release) {
                String str3 = getStorage$OneID_release().get(str2);
                if (str3 != null) {
                    try {
                        jSONObject = new JSONObject(str3);
                    } catch (JSONException unused) {
                        jSONObject = "\"" + str3 + "\"";
                    }
                    arrayList.add("\"" + str2 + "\":" + jSONObject);
                }
            }
        }
        bridgeMessage.executeCallback(this.javascriptExecutor, CollectionsKt.joinToString$default(arrayList, ",", "{", "}", 0, (CharSequence) null, (Function1) null, 56, (Object) null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v17, types: [android.content.Context, com.disney.id.android.lightbox.LightboxActivity] */
    public final void setData(String jsonBody) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS <- Web // setData // " + jsonBody, null, 4, null);
        Gson gson = this.gson;
        BridgeMessage bridgeMessage = (BridgeMessage) (gson == null ? gson.fromJson(jsonBody, BridgeMessage.class) : GsonInstrumentation.fromJson(gson, jsonBody, BridgeMessage.class));
        Map<String, Object> data$OneID_release = bridgeMessage.getData$OneID_release();
        if (data$OneID_release != null) {
            for (Map.Entry<String, Object> entry : data$OneID_release.entrySet()) {
                if (entry.getValue() != null) {
                    try {
                        Gson gson2 = this.gson;
                        Object value = entry.getValue();
                        JSONObject jSONObject = new JSONObject(gson2 == null ? gson2.toJson(value) : GsonInstrumentation.toJson(gson2, value));
                        if (StringsKt.endsWith$default(entry.getKey(), ".guest", false, 2, (Object) null)) {
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C4Replicator.REPLICATOR_AUTH_TOKEN);
                            if (jSONObjectOptJSONObject != null) {
                                Intrinsics.checkNotNull(jSONObjectOptJSONObject);
                                if (!jSONObjectOptJSONObject.has("created")) {
                                    String str2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZZ", Locale.US).format(new Date());
                                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(C4Replicator.REPLICATOR_AUTH_TOKEN);
                                    if (jSONObjectOptJSONObject2 != null) {
                                        jSONObjectOptJSONObject2.put("created", str2);
                                    }
                                }
                            } else {
                                Logger logger$OneID_release2 = getLogger$OneID_release();
                                String str3 = TAG;
                                Intrinsics.checkNotNullExpressionValue(str3, "TAG");
                                Logger.DefaultImpls.wtf$default(logger$OneID_release2, str3, "Lightbox provided us a guest that did not have a token", null, 4, null);
                            }
                        }
                        strValueOf = JSONObjectInstrumentation.toString(jSONObject);
                    } catch (JSONException unused) {
                        String string = entry.getValue().toString();
                        if (Intrinsics.areEqual(entry.getKey(), C4Replicator.REPLICATOR_AUTH_PASSWORD)) {
                            LightboxWebView.WebViewHolder holder = this.webView.getHolder();
                            Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.disney.id.android.lightbox.LightboxActivity");
                            ?? r10 = (LightboxActivity) holder;
                            if (BiometricSupport.DefaultImpls.isBiometricEnabled$default(getBiometrics$OneID_release(), r10, null, 2, null)) {
                                string = getBiometrics$OneID_release().encryptAfterAuthenticate(r10, string);
                                if (string == null || string.length() == 0) {
                                    Logger logger$OneID_release3 = getLogger$OneID_release();
                                    String str4 = TAG;
                                    Intrinsics.checkNotNullExpressionValue(str4, "TAG");
                                    Logger.DefaultImpls.i$default(logger$OneID_release3, str4, "Biometrics did not result in authentication", null, 4, null);
                                }
                            } else {
                                Logger logger$OneID_release4 = getLogger$OneID_release();
                                String str5 = TAG;
                                Intrinsics.checkNotNullExpressionValue(str5, "TAG");
                                Logger.DefaultImpls.e$default(logger$OneID_release4, str5, "Unable to encrypt and store password.  Biometrics support not available.", null, 4, null);
                            }
                        } else if (Intrinsics.areEqual(entry.getKey(), "touchOptOut") || Intrinsics.areEqual(entry.getKey(), "biometricsOptOut")) {
                            Tracker tracker$OneID_release = getTracker$OneID_release();
                            EventAction eventAction = EventAction.LOG_BIOMETRIC_OPTOUT;
                            String str6 = getSwid$OneID_release().get();
                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                            String str7 = String.format("optout(%s)", Arrays.copyOf(new Object[]{entry.getValue().toString()}, 1));
                            Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                            Tracker.DefaultImpls.trackInstantEvent$default(tracker$OneID_release, null, false, eventAction, str6, null, null, str7, null, false, 435, null);
                        }
                        strValueOf = String.valueOf(string);
                    }
                    Intrinsics.checkNotNull(strValueOf);
                    getStorage$OneID_release().put(entry.getKey(), strValueOf);
                } else {
                    Logger logger$OneID_release5 = getLogger$OneID_release();
                    String str8 = TAG;
                    Intrinsics.checkNotNullExpressionValue(str8, "TAG");
                    Logger.DefaultImpls.w$default(logger$OneID_release5, str8, "Lightbox sent us a null value for " + ((Object) entry.getKey()) + ".  Dropping.", null, 4, null);
                }
            }
        }
        Intrinsics.checkNotNull(bridgeMessage);
        BridgeMessage.executeCallback$default(bridgeMessage, this.javascriptExecutor, null, 2, null);
    }

    public final void clearData(String jsonBody) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS <- Web // clearData // " + jsonBody, null, 4, null);
        Gson gson = this.gson;
        BridgeMessage bridgeMessage = (BridgeMessage) (gson == null ? gson.fromJson(jsonBody, BridgeMessage.class) : GsonInstrumentation.fromJson(gson, jsonBody, BridgeMessage.class));
        List<String> keys$OneID_release = bridgeMessage.getKeys$OneID_release();
        if (keys$OneID_release != null) {
            Iterator<T> it = keys$OneID_release.iterator();
            while (it.hasNext()) {
                getStorage$OneID_release().put((String) it.next(), null);
            }
        }
        Intrinsics.checkNotNull(bridgeMessage);
        BridgeMessage.executeCallback$default(bridgeMessage, this.javascriptExecutor, null, 2, null);
    }

    public final void close() {
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS <- Web // close", null, 4, null);
        LightboxWebView.WebViewHolder holder = this.webView.getHolder();
        if (holder != null) {
            holder.complete();
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = !LightboxActivity.INSTANCE.isPresenting$OneID_release().get();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 20;
        while (!booleanRef.element && intRef.element > 0) {
            BuildersKt.runBlocking$default((CoroutineContext) null, new AnonymousClass1(intRef, booleanRef, null), 1, (Object) null);
        }
        long j = 2000 - (((long) intRef.element) * 100);
        Tracker.DefaultImpls.trackInstantEvent$default(getTracker$OneID_release(), null, false, EventAction.LOG_LIGHTBOX_CLOSE, getSwid$OneID_release().get(), null, null, "wait(" + j + " ms)", null, intRef.element <= 0, 179, null);
        this.webView.complete();
    }

    /* JADX INFO: renamed from: com.disney.id.android.lightbox.WebToNativeBridgeBase$close$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebToNativeBridgeBase.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.lightbox.WebToNativeBridgeBase$close$1", f = "WebToNativeBridgeBase.kt", i = {}, l = {379}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.IntRef $attemptsRemaining;
        final /* synthetic */ Ref.BooleanRef $lightBoxFinished;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Ref.IntRef intRef, Ref.BooleanRef booleanRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$attemptsRemaining = intRef;
            this.$lightBoxFinished = booleanRef;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$attemptsRemaining, this.$lightBoxFinished, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.$attemptsRemaining.element--;
                this.label = 1;
                if (DelayKt.delay(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$lightBoxFinished.element = !LightboxActivity.INSTANCE.isPresenting$OneID_release().get();
            return Unit.INSTANCE;
        }
    }

    public final void setCloseBehavior(final boolean showCloseButton, final boolean stopCloseEvent) {
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS <- Web // setCloseBehavior // showClose // " + showCloseButton + " // stopClose // " + stopCloseEvent, null, 4, null);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.id.android.lightbox.WebToNativeBridgeBase$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                WebToNativeBridgeBase.setCloseBehavior$lambda$8(this.f$0, showCloseButton, stopCloseEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCloseBehavior$lambda$8(WebToNativeBridgeBase webToNativeBridgeBase, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(webToNativeBridgeBase, "this$0");
        LightboxWebView.WebViewHolder holder = webToNativeBridgeBase.webView.getHolder();
        if (holder != null) {
            holder.setCloseBehavior(z, z2);
        }
    }

    public final void sendLogs(String jsonBody, String eventIdNameConversationId, String eventIdNameTransactionId) {
        Map<String, ? extends Object> map;
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Intrinsics.checkNotNullParameter(eventIdNameConversationId, "eventIdNameConversationId");
        Intrinsics.checkNotNullParameter(eventIdNameTransactionId, "eventIdNameTransactionId");
        String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(jsonBody, eventIdNameTransactionId, "transaction_id", false, 4, (Object) null), eventIdNameConversationId, "conversation_id", false, 4, (Object) null);
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS <- Web // sendLogs // " + strReplace$default, null, 4, null);
        try {
            Gson gson = this.gson;
            Type type = new TypeToken<HashMap<String, Object>>() { // from class: com.disney.id.android.lightbox.WebToNativeBridgeBase$sendLogs$logJSON$1
            }.getType();
            map = (Map) (gson == null ? gson.fromJson(strReplace$default, type) : GsonInstrumentation.fromJson(gson, strReplace$default, type));
        } catch (JsonSyntaxException e) {
            Logger logger$OneID_release2 = getLogger$OneID_release();
            String str2 = TAG;
            Intrinsics.checkNotNullExpressionValue(str2, "TAG");
            logger$OneID_release2.wtf(str2, "Web sent invalid JSON for sendLogs // " + strReplace$default, e);
            map = null;
        }
        if (map != null) {
            cancelLaunchTimer();
            getTracker$OneID_release().trackWebEvent(map);
        }
    }

    public final void openUrl(final String url, String options) {
        Intrinsics.checkNotNullParameter(url, Constants.BRAZE_WEBVIEW_URL_EXTRA);
        Intrinsics.checkNotNullParameter(options, "options");
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS <- Web // openUrl // url // " + url + " // options // " + options, null, 4, null);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.id.android.lightbox.WebToNativeBridgeBase$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                WebToNativeBridgeBase.openUrl$lambda$10(this.f$0, url);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openUrl$lambda$10(WebToNativeBridgeBase webToNativeBridgeBase, String str) {
        Intrinsics.checkNotNullParameter(webToNativeBridgeBase, "this$0");
        Intrinsics.checkNotNullParameter(str, "$url");
        LightboxWebView.WebViewHolder holder = webToNativeBridgeBase.webView.getHolder();
        if (holder != null) {
            holder.openUrl(str);
        }
    }

    public final void logout() {
        this.currentLightboxEvents.add("logout");
        LightboxWebView.WebViewOwner owner = this.webView.getOwner();
        if (owner != null) {
            owner.logout();
        }
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS <- Web // logout", null, 4, null);
    }

    public final void loginSuccess() {
        this.currentLightboxEvents.add("login-success");
        Logger logger$OneID_release = getLogger$OneID_release();
        String tAG$OneID_release = OneIDWebView.INSTANCE.getTAG$OneID_release();
        Intrinsics.checkNotNullExpressionValue(tAG$OneID_release, "<get-TAG>(...)");
        Logger.DefaultImpls.d$default(logger$OneID_release, tAG$OneID_release, "JS <- Web // loginSuccess", null, 4, null);
    }

    public final void reauthSuccess() {
        this.currentLightboxEvents.add("reauth-success");
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS <- Web // reauthSuccess", null, 4, null);
    }

    public final void createSuccess() {
        this.currentLightboxEvents.add("register-success");
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS <- Web // createSuccess", null, 4, null);
    }

    public static /* synthetic */ void updateSuccess$default(WebToNativeBridgeBase webToNativeBridgeBase, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        webToNativeBridgeBase.updateSuccess(str, z);
    }

    public final void updateSuccess(String data, boolean deleted) {
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        this.currentLightboxEvents.add("update-profile-success");
        Gson gson = this.gson;
        Type type = new TypeToken<HashMap<String, Object>>() { // from class: com.disney.id.android.lightbox.WebToNativeBridgeBase.updateSuccess.1
        }.getType();
        this.updateProfileDelta = (Map) (gson == null ? gson.fromJson(data, type) : GsonInstrumentation.fromJson(gson, data, type));
        this.accountDeleted = deleted;
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS <- Web // updateSuccess // " + data, null, 4, null);
    }

    public final void optInSuccess(String jsonBody) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        this.currentLightboxEvents.add("marketing-opt-in-success");
        Gson gson = this.gson;
        Type type = new TypeToken<List<? extends String>>() { // from class: com.disney.id.android.lightbox.WebToNativeBridgeBase$optInSuccess$data$1
        }.getType();
        this.newslettersResult = new NewslettersResult((List) (gson == null ? gson.fromJson(jsonBody, type) : GsonInstrumentation.fromJson(gson, jsonBody, type)));
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS <- Web // optInSuccess // " + jsonBody, null, 4, null);
    }

    public final void emailVerificationComplete(String status) {
        this.currentLightboxEvents.add("email-verification");
        Gson gson = this.gson;
        Type type = new TypeToken<String>() { // from class: com.disney.id.android.lightbox.WebToNativeBridgeBase.emailVerificationComplete.1
        }.getType();
        this.emailVerificationErrorCode = (String) (gson == null ? gson.fromJson(status, type) : GsonInstrumentation.fromJson(gson, status, type));
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS <- Web // emailVerificationComplete // " + status, null, 4, null);
    }

    public final void biometricCheck(String jsonBody, String stateKeyToUse) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Intrinsics.checkNotNullParameter(stateKeyToUse, "stateKeyToUse");
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "JS <- Web // biometricCheck // " + jsonBody, null, 4, null);
        Gson gson = this.gson;
        BridgeMessage bridgeMessage = (BridgeMessage) (gson == null ? gson.fromJson(jsonBody, BridgeMessage.class) : GsonInstrumentation.fromJson(gson, jsonBody, BridgeMessage.class));
        Map<String, Object> data$OneID_release = bridgeMessage.getData$OneID_release();
        Object obj = data$OneID_release != null ? data$OneID_release.get("conversationId") : null;
        LightboxWebView.WebViewHolder holder = this.webView.getHolder();
        Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.disney.id.android.lightbox.LightboxActivity");
        String bridgeBiometricResponse = getBiometrics$OneID_release().getBridgeBiometricResponse((LightboxActivity) holder, stateKeyToUse, (String) obj);
        if (Intrinsics.areEqual(stateKeyToUse, "touchid_state")) {
            bridgeMessage.executeCallback(this.javascriptExecutor, "'" + bridgeBiometricResponse + "'");
            return;
        }
        bridgeMessage.executeCallback(this.javascriptExecutor, bridgeBiometricResponse);
    }

    private final void startLaunchTimer(final String conversationId) {
        Runnable runnable = new Runnable() { // from class: com.disney.id.android.lightbox.WebToNativeBridgeBase$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                WebToNativeBridgeBase.startLaunchTimer$lambda$14(this.f$0, conversationId);
            }
        };
        this.timeoutRunnable = runnable;
        Handler handler = this.timeoutHandler;
        if (handler != null) {
            handler.postDelayed(runnable, 10000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startLaunchTimer$lambda$14(final WebToNativeBridgeBase webToNativeBridgeBase, String str) {
        Intrinsics.checkNotNullParameter(webToNativeBridgeBase, "this$0");
        Tracker.DefaultImpls.trackInstantEvent$default(webToNativeBridgeBase.getTracker$OneID_release(), str, false, EventAction.LOG_LIGHTBOX_TIMEOUT, webToNativeBridgeBase.getSwid$OneID_release().get(), null, null, null, null, false, 178, null);
        TraceFieldInterface holder = webToNativeBridgeBase.webView.getHolder();
        TraceFieldInterface traceFieldInterface = holder instanceof LightboxActivity ? (LightboxActivity) holder : null;
        if (traceFieldInterface != null) {
            new AlertDialog.Builder(traceFieldInterface).setMessage(webToNativeBridgeBase.getScalpController$OneID_release().getMessage("ERROR_TIMEOUT")).setPositiveButton(webToNativeBridgeBase.getScalpController$OneID_release().getMessage("DIALOG_OK"), new DialogInterface.OnClickListener() { // from class: com.disney.id.android.lightbox.WebToNativeBridgeBase$$ExternalSyntheticLambda4
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    WebToNativeBridgeBase.startLaunchTimer$lambda$14$lambda$13$lambda$11(this.f$0, dialogInterface, i);
                }
            }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.id.android.lightbox.WebToNativeBridgeBase$$ExternalSyntheticLambda5
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    WebToNativeBridgeBase.startLaunchTimer$lambda$14$lambda$13$lambda$12(this.f$0, dialogInterface);
                }
            }).create().show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startLaunchTimer$lambda$14$lambda$13$lambda$11(WebToNativeBridgeBase webToNativeBridgeBase, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(webToNativeBridgeBase, "this$0");
        webToNativeBridgeBase.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startLaunchTimer$lambda$14$lambda$13$lambda$12(WebToNativeBridgeBase webToNativeBridgeBase, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(webToNativeBridgeBase, "this$0");
        webToNativeBridgeBase.close();
    }

    public final void cancelLaunchTimer() {
        Handler handler;
        Runnable runnable = this.timeoutRunnable;
        if (runnable == null || (handler = this.timeoutHandler) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }
}
