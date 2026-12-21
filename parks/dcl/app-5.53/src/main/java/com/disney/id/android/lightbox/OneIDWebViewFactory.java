package com.disney.id.android.lightbox;

import android.content.Context;
import android.os.Looper;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.SWID;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.EventAction;
import com.disney.id.android.tracker.Tracker;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OneIDWebView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/disney/id/android/lightbox/OneIDWebViewFactory;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "conversationId", "Lcom/disney/id/android/lightbox/LightboxWebView;", "getOneIDWebView", "(Ljava/lang/String;)Lcom/disney/id/android/lightbox/LightboxWebView;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "webView", "Lcom/disney/id/android/lightbox/LightboxWebView;", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Lcom/disney/id/android/tracker/Tracker;", "tracker", "Lcom/disney/id/android/tracker/Tracker;", "getTracker$OneID_release", "()Lcom/disney/id/android/tracker/Tracker;", "setTracker$OneID_release", "(Lcom/disney/id/android/tracker/Tracker;)V", "Lcom/disney/id/android/SWID;", "swid", "Lcom/disney/id/android/SWID;", "getSwid$OneID_release", "()Lcom/disney/id/android/SWID;", "setSwid$OneID_release", "(Lcom/disney/id/android/SWID;)V", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nOneIDWebView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneIDWebView.kt\ncom/disney/id/android/lightbox/OneIDWebViewFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,630:1\n1#2:631\n*E\n"})
public final class OneIDWebViewFactory {
    private static final String TAG = OneIDWebViewFactory.class.getSimpleName();
    private final Context context;

    @Inject
    public Logger logger;

    @Inject
    public SWID swid;

    @Inject
    public Tracker tracker;
    private volatile LightboxWebView webView;

    public OneIDWebViewFactory(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        OneIDDagger.getComponent().inject(this);
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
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

    public final SWID getSwid$OneID_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    public static /* synthetic */ LightboxWebView getOneIDWebView$default(OneIDWebViewFactory oneIDWebViewFactory, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return oneIDWebViewFactory.getOneIDWebView(str);
    }

    public final LightboxWebView getOneIDWebView(String conversationId) {
        LightboxWebView lightboxWebView;
        LightboxWebView oneIDWebView;
        LightboxWebView lightboxWebView2 = this.webView;
        if (lightboxWebView2 != null) {
            return lightboxWebView2;
        }
        synchronized (this) {
            lightboxWebView = null;
            if (!Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                Tracker.DefaultImpls.trackInstantEvent$default(getTracker$OneID_release(), conversationId, false, EventAction.LOG_INSTANTIATE_WEBVIEW, getSwid$OneID_release().get(), null, null, "onuithread(false)", null, false, 178, null);
            } else {
                try {
                    oneIDWebView = this.webView;
                    if (oneIDWebView == null) {
                        oneIDWebView = new OneIDWebView(this.context);
                        this.webView = oneIDWebView;
                    }
                } catch (Exception e) {
                    String message = e.getMessage();
                    Logger logger$OneID_release = getLogger$OneID_release();
                    String str = TAG;
                    Intrinsics.checkNotNullExpressionValue(str, "TAG");
                    logger$OneID_release.e(str, "Webview instantiation failed, will retry // " + message, e);
                    Thread.sleep(1000L);
                    try {
                        oneIDWebView = this.webView;
                        if (oneIDWebView == null) {
                            oneIDWebView = new OneIDWebView(this.context);
                            this.webView = oneIDWebView;
                        }
                        Tracker.DefaultImpls.trackInstantEvent$default(getTracker$OneID_release(), conversationId, false, EventAction.LOG_INSTANTIATE_WEBVIEW, getSwid$OneID_release().get(), null, null, "retry(success),firsttry(" + message + ")", null, false, 178, null);
                    } catch (Exception e2) {
                        String message2 = e2.getMessage();
                        Logger logger$OneID_release2 = getLogger$OneID_release();
                        String str2 = TAG;
                        Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                        logger$OneID_release2.e(str2, "Webview instantiation failed on retry // " + message2, e2);
                        Tracker.DefaultImpls.trackInstantEvent$default(getTracker$OneID_release(), conversationId, false, EventAction.LOG_INSTANTIATE_WEBVIEW, getSwid$OneID_release().get(), null, null, "retry(failure),firsttry(" + message + "),secondtry(" + message2 + ")", null, false, 178, null);
                    }
                }
                lightboxWebView = oneIDWebView;
            }
        }
        return lightboxWebView;
    }
}
