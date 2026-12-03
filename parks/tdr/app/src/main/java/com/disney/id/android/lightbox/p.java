package com.disney.id.android.lightbox;

import V3.C0717d;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.disney.id.android.Guest;
import com.disney.id.android.LightboxData;
import com.disney.id.android.NewslettersResult;
import com.disney.id.android.Z;
import com.disney.id.android.bundler.BundlerCallbackData;
import com.disney.id.android.tracker.TrackerEventKey;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import za.G;

/* JADX INFO: compiled from: OneIDWebView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0013*\u0002Ss\b\u0001\u0018\u0000 \u0084\u00012\u00020\u00012\u00020\u0002:\u0001\u001dB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\rJ!\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010\rJ\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\rR\"\u0010(\u001a\u00020!8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010/\u001a\u00020)8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001d\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00106\u001a\u0002008\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0016\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010=\u001a\u0002078\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001f\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010D\u001a\u00020>8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b \u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010ER\u0016\u0010H\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010ER\u0016\u0010J\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010ER\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u001e\u0010[\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u001e\u0010^\u001a\n\u0012\u0004\u0012\u00020\\\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010ZR\"\u0010c\u001a\u00020\u00148\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u0010E\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010f\u001a\u00020\u00148\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010E\u001a\u0004\bd\u0010`\"\u0004\be\u0010bR2\u0010n\u001a\u0012\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010g8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u0016\u0010r\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010u\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010tR\u0014\u0010x\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bv\u0010wR(\u0010~\u001a\u0004\u0018\u00010X2\b\u0010y\u001a\u0004\u0018\u00010X8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R,\u0010\u0083\u0001\u001a\u0004\u0018\u00010\\2\b\u0010y\u001a\u0004\u0018\u00010\\8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0085\u0001"}, d2 = {"Lcom/disney/id/android/lightbox/p;", "Landroid/webkit/WebView;", "Lcom/disney/id/android/lightbox/k;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/disney/id/android/tracker/TrackerEventKey;", "key", "Lza/G;", "r", "(Lcom/disney/id/android/tracker/TrackerEventKey;)V", "n", "()V", "", "version", "f", "(Ljava/lang/String;)V", "appContext", "conversationEventKey", "", "forceLoadBundle", "c", "(Landroid/content/Context;Lcom/disney/id/android/tracker/TrackerEventKey;Z)Z", "o", "Lcom/disney/id/android/lightbox/k$b;", "page", "Lb4/k;", "event", "b", "(Lcom/disney/id/android/lightbox/k$b;Lb4/k;)V", "d", "e", "LX3/c;", "a", "LX3/c;", "getOneIDStorage$OneID_release", "()LX3/c;", "setOneIDStorage$OneID_release", "(LX3/c;)V", "oneIDStorage", "LY3/a;", "LY3/a;", "getLogger$OneID_release", "()LY3/a;", "setLogger$OneID_release", "(LY3/a;)V", "logger", "LT3/a;", "LT3/a;", "getBundle$OneID_release", "()LT3/a;", "setBundle$OneID_release", "(LT3/a;)V", "bundle", "Lb4/n;", "Lb4/n;", "getTracker$OneID_release", "()Lb4/n;", "setTracker$OneID_release", "(Lb4/n;)V", "tracker", "Lcom/disney/id/android/Z;", "Lcom/disney/id/android/Z;", "getSwid$OneID_release", "()Lcom/disney/id/android/Z;", "setSwid$OneID_release", "(Lcom/disney/id/android/Z;)V", "swid", "Z", "isAttachedToActivity", "g", "canBridgeBeInjected", "h", "doesBridgeNeedToBeInjected", "Landroid/os/Handler;", "i", "Landroid/os/Handler;", "lightboxReadyTimeoutHandler", "Ljava/lang/Runnable;", "j", "Ljava/lang/Runnable;", "lightboxReadyTimeoutRunnable", "com/disney/id/android/lightbox/p$e", "k", "Lcom/disney/id/android/lightbox/p$e;", "oneIDWVC", "Ljava/lang/ref/WeakReference;", "Lcom/disney/id/android/lightbox/k$c;", "l", "Ljava/lang/ref/WeakReference;", "weakHolder", "Lcom/disney/id/android/lightbox/k$d;", "m", "weakOwner", "getBundleLoaded", "()Z", "setBundleLoaded", "(Z)V", "bundleLoaded", "getLightboxReady", "setLightboxReady", "lightboxReady", "Lza/q;", "p", "Lza/q;", "getPendingPageAndEvent", "()Lza/q;", "setPendingPageAndEvent", "(Lza/q;)V", "pendingPageAndEvent", "Lcom/disney/id/android/lightbox/B;", "q", "Lcom/disney/id/android/lightbox/B;", "webViewBridge", "com/disney/id/android/lightbox/p$c", "Lcom/disney/id/android/lightbox/p$c;", "javascriptExecutor", "getUserAgent", "()Ljava/lang/String;", "userAgent", "value", "getHolder", "()Lcom/disney/id/android/lightbox/k$c;", "setHolder", "(Lcom/disney/id/android/lightbox/k$c;)V", "holder", "getOwner", "()Lcom/disney/id/android/lightbox/k$d;", "setOwner", "(Lcom/disney/id/android/lightbox/k$d;)V", "owner", "s", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
@SuppressLint({"SetJavaScriptEnabled, JavascriptInterface"})
public final class p extends WebView implements k {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f16437t = p.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public X3.c oneIDStorage;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Y3.a logger;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Xa.a bundle;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public b4.n tracker;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Z swid;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isAttachedToActivity;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean canBridgeBeInjected;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean doesBridgeNeedToBeInjected;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Handler lightboxReadyTimeoutHandler;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private Runnable lightboxReadyTimeoutRunnable;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final e oneIDWVC;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private WeakReference<k.c> weakHolder;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private WeakReference<k.d> weakOwner;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private boolean bundleLoaded;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean lightboxReady;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private za.q<? extends k.b, b4.k> pendingPageAndEvent;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private B webViewBridge;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final c javascriptExecutor;

    /* JADX INFO: compiled from: OneIDWebView.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"com/disney/id/android/lightbox/p$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "Lza/G;", "onViewDetachedFromWindow", "(Landroid/view/View;)V", "onViewAttachedToWindow", "Landroid/content/Context;", "a", "Landroid/content/Context;", "originalContext", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private Context originalContext;

        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v4) {
            kotlin.jvm.internal.t.f(v4, "v");
            Y3.a logger$OneID_release = p.this.getLogger$OneID_release();
            String strA = p.INSTANCE.a();
            kotlin.jvm.internal.t.e(strA, "TAG");
            Y3.a.C0062a.a(logger$OneID_release, strA, "attach", null, 4, null);
            p.this.isAttachedToActivity = true;
            Context context = v4.getContext();
            kotlin.jvm.internal.t.d(context, "null cannot be cast to non-null type android.content.MutableContextWrapper");
            MutableContextWrapper mutableContextWrapper = (MutableContextWrapper) context;
            Context baseContext = mutableContextWrapper.getBaseContext();
            kotlin.jvm.internal.t.e(baseContext, "contextWrapper.baseContext");
            this.originalContext = baseContext;
            ViewParent parent = ((p) v4).getParent();
            kotlin.jvm.internal.t.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            mutableContextWrapper.setBaseContext(((ViewGroup) parent).getContext());
            p.this.o();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v4) {
            kotlin.jvm.internal.t.f(v4, "v");
            Y3.a logger$OneID_release = p.this.getLogger$OneID_release();
            String strA = p.INSTANCE.a();
            kotlin.jvm.internal.t.e(strA, "TAG");
            Y3.a.C0062a.a(logger$OneID_release, strA, "detach", null, 4, null);
            p.this.isAttachedToActivity = false;
            Context context = v4.getContext();
            kotlin.jvm.internal.t.d(context, "null cannot be cast to non-null type android.content.MutableContextWrapper");
            MutableContextWrapper mutableContextWrapper = (MutableContextWrapper) context;
            Context context2 = this.originalContext;
            if (context2 == null) {
                kotlin.jvm.internal.t.w("originalContext");
                context2 = null;
            }
            mutableContextWrapper.setBaseContext(context2);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.lightbox.p$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OneIDWebView.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u0014\u0010\r\u001a\u00020\f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/lightbox/p$b;", "", "<init>", "()V", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "EXTRA_WEB_VIEW_TAG", "NATIVE_TO_WEB_BRIDGE_NAME", "", "SHOW_PAGE_REQUEST_CODE", "J", "SUPPORTED_BY_WEB_VIEW_COMPACT", "WEB_TO_NATIVE_BRIDGE_NAME", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final String a() {
            return p.f16437t;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: OneIDWebView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/id/android/lightbox/p$c", "Lcom/disney/id/android/lightbox/f;", "", "js", "Lza/G;", "a", "(Ljava/lang/String;)V", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class c implements f {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(p pVar, String str) {
            kotlin.jvm.internal.t.f(pVar, "this$0");
            kotlin.jvm.internal.t.f(str, "$js");
            pVar.loadUrl("javascript:" + str);
        }

        @Override // com.disney.id.android.lightbox.f
        public void a(final String js) {
            kotlin.jvm.internal.t.f(js, "js");
            Y3.a logger$OneID_release = p.this.getLogger$OneID_release();
            String strA = p.INSTANCE.a();
            kotlin.jvm.internal.t.e(strA, "TAG");
            Y3.a.C0062a.a(logger$OneID_release, strA, "JS -> Web // executeJavascript\n" + js, null, 4, null);
            final p pVar = p.this;
            pVar.post(new Runnable() { // from class: com.disney.id.android.lightbox.q
                @Override // java.lang.Runnable
                public final void run() {
                    p.c.c(pVar, js);
                }
            });
        }
    }

    /* JADX INFO: compiled from: OneIDWebView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/disney/id/android/lightbox/p$d", "LT3/b;", "Lcom/disney/id/android/bundler/BundlerCallbackData;", Guest.DATA, "Lza/G;", "c", "(Lcom/disney/id/android/bundler/BundlerCallbackData;)V", "b", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class d implements Xa.b<BundlerCallbackData> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f16460b;

        d(TrackerEventKey trackerEventKey) {
            this.f16460b = trackerEventKey;
        }

        @Override // Xa.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(BundlerCallbackData data) {
            kotlin.jvm.internal.t.f(data, Guest.DATA);
            Y3.a logger$OneID_release = p.this.getLogger$OneID_release();
            String strA = p.INSTANCE.a();
            kotlin.jvm.internal.t.e(strA, "TAG");
            Y3.a.C0062a.b(logger$OneID_release, strA, "Failed to load the bundle: " + data.getError(), null, 4, null);
            p.this.setBundleLoaded(false);
        }

        @Override // Xa.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSuccess(BundlerCallbackData data) {
            G g5;
            kotlin.jvm.internal.t.f(data, Guest.DATA);
            p.this.doesBridgeNeedToBeInjected = true;
            String bundleString = data.getBundleString();
            if (bundleString != null) {
                p pVar = p.this;
                pVar.loadDataWithBaseURL(data.getBundlerURL(), bundleString, "text/html", "UTF-8", null);
                pVar.setBundleLoaded(true);
                g5 = G.a;
            } else {
                g5 = null;
            }
            if (g5 == null) {
                p pVar2 = p.this;
                pVar2.setBundleLoaded(false);
                Y3.a logger$OneID_release = pVar2.getLogger$OneID_release();
                String strA = p.INSTANCE.a();
                kotlin.jvm.internal.t.e(strA, "TAG");
                Y3.a.C0062a.b(logger$OneID_release, strA, "loadBundle called with null bundleString", null, 4, null);
            }
            TrackerEventKey trackerEventKey = this.f16460b;
            if (trackerEventKey != null) {
                b4.n.a.a(p.this.getTracker$OneID_release(), trackerEventKey, false, null, null, null, false, 62, null);
            }
        }
    }

    /* JADX INFO: compiled from: OneIDWebView.kt */
    @Metadata(d1 = {"\u0000?\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J-\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0016\u001a\u00020\u00152\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/disney/id/android/lightbox/p$e", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "Landroid/webkit/SslErrorHandler;", "handler", "Landroid/net/http/SslError;", "error", "Lza/G;", "onReceivedSslError", "(Landroid/webkit/WebView;Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V", "", "url", "Landroid/graphics/Bitmap;", "favIcon", "onPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Landroid/webkit/WebResourceRequest;", "request", "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class e extends WebViewClient {
        e() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            kotlin.jvm.internal.t.f(view, "view");
            kotlin.jvm.internal.t.f(url, "url");
            Y3.a logger$OneID_release = p.this.getLogger$OneID_release();
            String strA = p.INSTANCE.a();
            kotlin.jvm.internal.t.e(strA, "TAG");
            Y3.a.C0062a.a(logger$OneID_release, strA, "WVC // onPageFinished // " + url, null, 4, null);
            p.this.canBridgeBeInjected = true;
            p.this.o();
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favIcon) {
            kotlin.jvm.internal.t.f(view, "view");
            kotlin.jvm.internal.t.f(url, "url");
            Y3.a logger$OneID_release = p.this.getLogger$OneID_release();
            String strA = p.INSTANCE.a();
            kotlin.jvm.internal.t.e(strA, "TAG");
            Y3.a.C0062a.a(logger$OneID_release, strA, "WVC // onPageStarted // " + url, null, 4, null);
        }

        @Override // android.webkit.WebViewClient
        @SuppressLint({"WebViewClientOnReceivedSslError"})
        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            super.onReceivedSslError(view, handler, error);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            Y3.a logger$OneID_release = p.this.getLogger$OneID_release();
            String strA = p.INSTANCE.a();
            kotlin.jvm.internal.t.e(strA, "TAG");
            Y3.a.C0062a.a(logger$OneID_release, strA, "WVC // shouldOverrideUrlLoading // " + (request != null ? request.getUrl() : null), null, 4, null);
            if (view != null) {
                WebView webView = new WebView(view.getContext());
                webView.setTag("EXTRA_WEBVIEW");
                webView.getSettings().setJavaScriptEnabled(true);
                webView.setWebViewClient(new WebViewClient());
                webView.loadUrl(String.valueOf(request != null ? request.getUrl() : null));
                ViewParent parent = view.getParent();
                kotlin.jvm.internal.t.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).addView(webView);
            }
            return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context) {
        super(new MutableContextWrapper(context));
        kotlin.jvm.internal.t.f(context, "context");
        this.doesBridgeNeedToBeInjected = true;
        e eVar = new e();
        this.oneIDWVC = eVar;
        this.javascriptExecutor = new c();
        C0717d.a().s(this);
        Y3.a logger$OneID_release = getLogger$OneID_release();
        String str = f16437t;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(logger$OneID_release, str, "webview init", null, 4, null);
        this.lightboxReadyTimeoutHandler = new Handler(Looper.getMainLooper());
        setWebViewClient(eVar);
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setBuiltInZoomControls(false);
        setBackgroundColor(0);
        setVerticalScrollBarEnabled(false);
        addOnAttachStateChangeListener(new a());
        setAlpha(0.0f);
    }

    private final void n() {
        Handler handler;
        Runnable runnable = this.lightboxReadyTimeoutRunnable;
        if (runnable == null || (handler = this.lightboxReadyTimeoutHandler) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(p pVar, za.q qVar) {
        kotlin.jvm.internal.t.f(pVar, "this$0");
        kotlin.jvm.internal.t.f(qVar, "$pending");
        Y3.a logger$OneID_release = pVar.getLogger$OneID_release();
        String str = f16437t;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(logger$OneID_release, str, "showing a pending event", null, 4, null);
        pVar.b((k.b) qVar.c(), (b4.k) qVar.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(p pVar, b4.k kVar, long j5) {
        kotlin.jvm.internal.t.f(pVar, "this$0");
        if (j5 == Long.MAX_VALUE || j5 == -1) {
            pVar.animate().alpha(1.0f).setDuration(250L);
            return;
        }
        Y3.a logger$OneID_release = pVar.getLogger$OneID_release();
        String str = f16437t;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.e(logger$OneID_release, str, "VisualStateCallback return code has unexpected value " + j5, null, 4, null);
        if (kVar != null) {
            kVar.a("BROWSER_LAUNCH_FAILURE", "CLIENT_FAILURE", "error(unexpectedcode" + j5 + ")");
        }
    }

    private final void r(final TrackerEventKey key) {
        Runnable runnable = new Runnable() { // from class: com.disney.id.android.lightbox.m
            @Override // java.lang.Runnable
            public final void run() {
                p.s(this.f16431a, key);
            }
        };
        this.lightboxReadyTimeoutRunnable = runnable;
        Handler handler = this.lightboxReadyTimeoutHandler;
        if (handler != null) {
            handler.postDelayed(runnable, 10000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(p pVar, TrackerEventKey trackerEventKey) {
        kotlin.jvm.internal.t.f(pVar, "this$0");
        if (pVar.getPendingPageAndEvent() == null) {
            pVar.n();
            return;
        }
        Y3.a logger$OneID_release = pVar.getLogger$OneID_release();
        String str = f16437t;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(logger$OneID_release, str, "LightboxReadyTimer expired. About to force load bundle.", null, 4, null);
        Context context = pVar.getContext();
        kotlin.jvm.internal.t.e(context, "context");
        pVar.c(context, trackerEventKey, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(p pVar) {
        kotlin.jvm.internal.t.f(pVar, "this$0");
        B b5 = pVar.webViewBridge;
        if (b5 == null) {
            kotlin.jvm.internal.t.w("webViewBridge");
            b5 = null;
        }
        pVar.addJavascriptInterface(b5, "didWebToNative");
    }

    @Override // com.disney.id.android.lightbox.k
    public void b(k.b page, final b4.k event) {
        kotlin.jvm.internal.t.f(page, "page");
        setAlpha(0.0f);
        k.c holder = getHolder();
        if (holder != null) {
            holder.M();
        }
        B b5 = null;
        if (!getLightboxReady()) {
            Y3.a logger$OneID_release = getLogger$OneID_release();
            String str = f16437t;
            kotlin.jvm.internal.t.e(str, "TAG");
            Y3.a.C0062a.c(logger$OneID_release, str, "Lightbox not initialized", null, 4, null);
            n();
            setPendingPageAndEvent(new za.q<>(page, event));
            r(event != null ? event.h() : null);
            return;
        }
        setPendingPageAndEvent(null);
        if (k.b.NEWSLETTERS == page) {
            B b6 = this.webViewBridge;
            if (b6 == null) {
                kotlin.jvm.internal.t.w("webViewBridge");
                b6 = null;
            }
            b6.f("marketing-opt-in-success");
            B b7 = this.webViewBridge;
            if (b7 == null) {
                kotlin.jvm.internal.t.w("webViewBridge");
                b7 = null;
            }
            b7.e(new NewslettersResult(kotlin.collections.q.e("")));
        }
        B b8 = this.webViewBridge;
        if (b8 == null) {
            kotlin.jvm.internal.t.w("webViewBridge");
        } else {
            b5 = b8;
        }
        b5.b(page, event);
        if (p009b2.d.a("VISUAL_STATE_CALLBACK")) {
            p009b2.c.e(this, Long.MAX_VALUE, new b2.c.b() { // from class: com.disney.id.android.lightbox.l
                @Override // b2.c.b
                public final void onComplete(long j5) {
                    p.q(this.f16429a, event, j5);
                }
            });
            return;
        }
        Y3.a logger$OneID_release2 = getLogger$OneID_release();
        String str2 = f16437t;
        kotlin.jvm.internal.t.e(str2, "TAG");
        Y3.a.C0062a.c(logger$OneID_release2, str2, "No visual state callback", null, 4, null);
        animate().alpha(1.0f).setDuration(250L);
    }

    @Override // com.disney.id.android.lightbox.k
    public boolean c(Context appContext, TrackerEventKey conversationEventKey, boolean forceLoadBundle) {
        b4.k kVarH;
        kotlin.jvm.internal.t.f(appContext, "appContext");
        TrackerEventKey trackerEventKeyC = b4.n.a.c(getTracker$OneID_release(), conversationEventKey != null ? conversationEventKey.getId() : null, b4.c.f13449p0, getSwid$OneID_release().get(), null, null, 24, null);
        if (forceLoadBundle && (kVarH = getTracker$OneID_release().h(trackerEventKeyC)) != null) {
            kVarH.a("BUNDLE_LOAD_ERROR", "CLIENT_FAILURE", "bundle(forceloadsuccess" + getBundleLoaded() + ")");
        }
        Y3.a logger$OneID_release = getLogger$OneID_release();
        String str = f16437t;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(logger$OneID_release, str, "Loading bundle", null, 4, null);
        getBundle$OneID_release().d(trackerEventKeyC, new d(trackerEventKeyC));
        setLightboxReady(false);
        return getBundleLoaded();
    }

    @Override // com.disney.id.android.lightbox.k
    public void d() {
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Map<String, Object> mapL;
        NewslettersResult newslettersResult;
        String str;
        boolean zM = true;
        B b5 = null;
        if (getLightboxReady()) {
            B b6 = this.webViewBridge;
            if (b6 == null) {
                kotlin.jvm.internal.t.w("webViewBridge");
                b6 = null;
            }
            boolean zH = b6.h();
            B b7 = this.webViewBridge;
            if (b7 == null) {
                kotlin.jvm.internal.t.w("webViewBridge");
                b7 = null;
            }
            boolean zK = b7.k();
            B b8 = this.webViewBridge;
            if (b8 == null) {
                kotlin.jvm.internal.t.w("webViewBridge");
                b8 = null;
            }
            NewslettersResult newslettersResultJ = b8.j();
            B b9 = this.webViewBridge;
            if (b9 == null) {
                kotlin.jvm.internal.t.w("webViewBridge");
                b9 = null;
            }
            String strD = b9.d();
            B b10 = this.webViewBridge;
            if (b10 == null) {
                kotlin.jvm.internal.t.w("webViewBridge");
                b10 = null;
            }
            zM = true ^ b10.m();
            B b11 = this.webViewBridge;
            if (b11 == null) {
                kotlin.jvm.internal.t.w("webViewBridge");
                b11 = null;
            }
            boolean zN = b11.n();
            B b12 = this.webViewBridge;
            if (b12 == null) {
                kotlin.jvm.internal.t.w("webViewBridge");
                b12 = null;
            }
            mapL = b12.l();
            B b13 = this.webViewBridge;
            if (b13 == null) {
                kotlin.jvm.internal.t.w("webViewBridge");
                b13 = null;
            }
            boolean zC = b13.c();
            B b14 = this.webViewBridge;
            if (b14 == null) {
                kotlin.jvm.internal.t.w("webViewBridge");
            } else {
                b5 = b14;
            }
            b5.g();
            str = strD;
            z7 = zC;
            z5 = zH;
            newslettersResult = newslettersResultJ;
            z4 = zN;
            z6 = zK;
        } else {
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            mapL = null;
            newslettersResult = null;
            str = null;
        }
        boolean z8 = zM;
        k.d owner = getOwner();
        if (owner != null) {
            owner.c(new LightboxData(z8, z4, z5, z6, mapL, newslettersResult, str, z7));
        }
    }

    @Override // com.disney.id.android.lightbox.k
    public void e() {
        final za.q<k.b, b4.k> pendingPageAndEvent = getPendingPageAndEvent();
        if (pendingPageAndEvent != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.id.android.lightbox.n
                @Override // java.lang.Runnable
                public final void run() {
                    p.p(this.f16433a, pendingPageAndEvent);
                }
            });
        }
    }

    @Override // com.disney.id.android.lightbox.k
    public void f(String version) {
        String useVersion;
        kotlin.jvm.internal.t.f(version, "version");
        Y3.a logger$OneID_release = getLogger$OneID_release();
        String str = f16437t;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(logger$OneID_release, str, "WebView told to use version " + version, null, 4, null);
        B b5 = this.webViewBridge;
        if (b5 != null) {
            if (b5 == null) {
                kotlin.jvm.internal.t.w("webViewBridge");
                b5 = null;
            }
            useVersion = b5.getUseVersion();
        } else {
            useVersion = "";
        }
        if (kotlin.jvm.internal.t.a(useVersion, version)) {
            return;
        }
        setBundleLoaded(false);
        setLightboxReady(false);
        this.webViewBridge = kotlin.jvm.internal.t.a(version, "v4") ? new WebViewBridgeV4(this, this.javascriptExecutor) : new C(this, this.javascriptExecutor);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.id.android.lightbox.o
            @Override // java.lang.Runnable
            public final void run() {
                p.t(this.f16435a);
            }
        });
    }

    public final Xa.a getBundle$OneID_release() {
        Xa.a aVar = this.bundle;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.t.w("bundle");
        return null;
    }

    @Override // com.disney.id.android.lightbox.k
    public boolean getBundleLoaded() {
        return this.bundleLoaded;
    }

    @Override // com.disney.id.android.lightbox.k
    public k.c getHolder() {
        WeakReference<k.c> weakReference = this.weakHolder;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.disney.id.android.lightbox.k
    public boolean getLightboxReady() {
        return this.lightboxReady;
    }

    public final Y3.a getLogger$OneID_release() {
        Y3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.t.w("logger");
        return null;
    }

    public final X3.c getOneIDStorage$OneID_release() {
        X3.c cVar = this.oneIDStorage;
        if (cVar != null) {
            return cVar;
        }
        kotlin.jvm.internal.t.w("oneIDStorage");
        return null;
    }

    @Override // com.disney.id.android.lightbox.k
    public k.d getOwner() {
        WeakReference<k.d> weakReference = this.weakOwner;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public za.q<k.b, b4.k> getPendingPageAndEvent() {
        return this.pendingPageAndEvent;
    }

    public final Z getSwid$OneID_release() {
        Z z4 = this.swid;
        if (z4 != null) {
            return z4;
        }
        kotlin.jvm.internal.t.w("swid");
        return null;
    }

    public final b4.n getTracker$OneID_release() {
        b4.n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        kotlin.jvm.internal.t.w("tracker");
        return null;
    }

    @Override // com.disney.id.android.lightbox.k
    public String getUserAgent() {
        String userAgentString = getSettings().getUserAgentString();
        kotlin.jvm.internal.t.e(userAgentString, "settings.userAgentString");
        return userAgentString;
    }

    public void o() {
        Y3.a logger$OneID_release = getLogger$OneID_release();
        String str = f16437t;
        kotlin.jvm.internal.t.e(str, "TAG");
        Y3.a.C0062a.a(logger$OneID_release, str, "initializing bridge // attached = " + this.isAttachedToActivity + ", can = " + this.canBridgeBeInjected + ", need = " + this.doesBridgeNeedToBeInjected, null, 4, null);
        if (this.isAttachedToActivity && this.canBridgeBeInjected && this.doesBridgeNeedToBeInjected) {
            this.doesBridgeNeedToBeInjected = false;
            B b5 = this.webViewBridge;
            if (b5 == null) {
                kotlin.jvm.internal.t.w("webViewBridge");
                b5 = null;
            }
            b5.i();
            Y3.a logger$OneID_release2 = getLogger$OneID_release();
            kotlin.jvm.internal.t.e(str, "TAG");
            Y3.a.C0062a.a(logger$OneID_release2, str, "bridge injected", null, 4, null);
        }
    }

    public final void setBundle$OneID_release(Xa.a aVar) {
        kotlin.jvm.internal.t.f(aVar, "<set-?>");
        this.bundle = aVar;
    }

    public void setBundleLoaded(boolean z4) {
        this.bundleLoaded = z4;
    }

    @Override // com.disney.id.android.lightbox.k
    public void setHolder(k.c cVar) {
        this.weakHolder = cVar != null ? new WeakReference<>(cVar) : null;
    }

    @Override // com.disney.id.android.lightbox.k
    public void setLightboxReady(boolean z4) {
        this.lightboxReady = z4;
    }

    public final void setLogger$OneID_release(Y3.a aVar) {
        kotlin.jvm.internal.t.f(aVar, "<set-?>");
        this.logger = aVar;
    }

    public final void setOneIDStorage$OneID_release(X3.c cVar) {
        kotlin.jvm.internal.t.f(cVar, "<set-?>");
        this.oneIDStorage = cVar;
    }

    @Override // com.disney.id.android.lightbox.k
    public void setOwner(k.d dVar) {
        this.weakOwner = dVar != null ? new WeakReference<>(dVar) : null;
    }

    public void setPendingPageAndEvent(za.q<? extends k.b, b4.k> qVar) {
        this.pendingPageAndEvent = qVar;
    }

    public final void setSwid$OneID_release(Z z4) {
        kotlin.jvm.internal.t.f(z4, "<set-?>");
        this.swid = z4;
    }

    public final void setTracker$OneID_release(b4.n nVar) {
        kotlin.jvm.internal.t.f(nVar, "<set-?>");
        this.tracker = nVar;
    }
}
