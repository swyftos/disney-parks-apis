package com.contentsquare.android.sdk;

import android.app.Activity;
import android.os.Handler;
import android.webkit.WebView;
import androidx.annotation.VisibleForTesting;
import com.amazonaws.services.s3.internal.Constants;
import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.communication.ScreenViewTracker;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.utils.ExtensionsKt;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class A8 {

    @NotNull
    public static final Map<Integer, String> l = MapsKt.mapOf(new Pair[]{TuplesKt.to(25, "Custom error"), TuplesKt.to(26, "Javascript error"), TuplesKt.to(21, "API error")});

    @NotNull
    public final Handler a;

    @NotNull
    public final AbstractC0124a b;

    @NotNull
    public final C0167e2 c;

    @NotNull
    public final C0214j d;

    @NotNull
    public final E1 e;

    @NotNull
    public final C0353x1 f;

    @NotNull
    public final ScreenViewTracker g;

    @NotNull
    public final Logger h;

    @NotNull
    public final WeakReference<Activity> i;

    @NotNull
    public final WeakReference<WebView> j;
    public boolean k;

    public A8(Activity activity, Handler handler, WebView webView, C0190g5 c0190g5, C0167e2 c0167e2, C0214j c0214j, E1 e1, C0353x1 c0353x1, ScreenViewTracker screenViewTracker) {
        Logger logger = new Logger("WebViewAnalyticsEventProcessor");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(c0190g5, "screenChangedCallback");
        Intrinsics.checkNotNullParameter(c0167e2, "gestureProcessor");
        Intrinsics.checkNotNullParameter(c0214j, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(e1, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(c0353x1, "eventLimiter");
        Intrinsics.checkNotNullParameter(screenViewTracker, "screenViewTracker");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = handler;
        this.b = c0190g5;
        this.c = c0167e2;
        this.d = c0214j;
        this.e = e1;
        this.f = c0353x1;
        this.g = screenViewTracker;
        this.h = logger;
        this.i = new WeakReference<>(activity);
        this.j = new WeakReference<>(webView);
        this.k = true;
    }

    public final void a(int i) {
        String str = l.get(Integer.valueOf(i));
        this.h.i("Limit of 20 " + str + "s per screenview has been reached for the current screenview. " + str + " collection is paused until next screenview");
    }

    public final void b(int i) {
        if (this.g.isSentBeforeFirstScreen()) {
            String str = l.get(Integer.valueOf(i));
            this.h.i("No screenview detected. " + str + " is linked to screenviews. Please implement screenview tracking to enable it.");
        }
    }

    @VisibleForTesting
    public final void c(@NotNull final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "dataJsonObject");
        this.a.post(new Runnable() { // from class: com.contentsquare.android.sdk.A8$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                A8.a(this.f$0, jSONObject);
            }
        });
    }

    public final void a() {
        final WebView webView = this.j.get();
        if (!this.k || webView == null) {
            return;
        }
        this.k = false;
        this.a.post(new Runnable() { // from class: com.contentsquare.android.sdk.A8$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                A8.a(this.f$0, webView);
            }
        });
    }

    public final boolean b(@NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "json");
        boolean zA = C0352x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.WEBVIEW_API_ERRORS);
        if (zA) {
            E1 e1 = this.e;
            Intrinsics.checkNotNullParameter(e1, "eventsBuildersFactory");
            Intrinsics.checkNotNullParameter(jSONObject, "dataJsonObject");
            C0297r3.a aVar = (C0297r3.a) E1.a(e1, 21);
            aVar.k = ExtensionsKt.getStringOrNull(jSONObject, Constants.URL_ENCODING);
            Integer intOrNull = ExtensionsKt.getIntOrNull(jSONObject, "statusCode");
            aVar.o = intOrNull != null ? intOrNull.intValue() : 0;
            Long longOrNull = ExtensionsKt.getLongOrNull(jSONObject, "responseTime");
            aVar.n = longOrNull != null ? longOrNull.longValue() : 0L;
            Long longOrNull2 = ExtensionsKt.getLongOrNull(jSONObject, "requestTime");
            aVar.m = longOrNull2 != null ? longOrNull2.longValue() : 0L;
            aVar.l = ExtensionsKt.getStringOrNull(jSONObject, "method");
            aVar.p = "webview";
            this.d.a(aVar);
        }
        return zA;
    }

    public static final void a(A8 a8, WebView webView) {
        Intrinsics.checkNotNullParameter(a8, "this$0");
        a8.h.p("WebView Tracking Tag is detected on page: " + webView.getUrl());
    }

    public final void a(@Nullable String str, @Nullable String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str3, "level");
        try {
            String upperCase = str3.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            int iA = y8.a(upperCase);
            if (iA == 3 || iA == 4) {
                this.h.i("[WebView JS log] (" + str2 + ") " + str);
            }
        } catch (IllegalArgumentException e) {
            Q2.a(this.h, "Error while parsing the log level: " + str3, e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00c9 A[Catch: JSONException -> 0x004b, TryCatch #0 {JSONException -> 0x004b, blocks: (B:3:0x0008, B:7:0x003f, B:28:0x00c9, B:30:0x00da, B:32:0x00ee, B:33:0x00f2, B:12:0x0052, B:14:0x006b, B:17:0x007d, B:19:0x0096, B:22:0x00a8, B:24:0x00b6, B:34:0x00fb), top: B:38:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00da A[Catch: JSONException -> 0x004b, TryCatch #0 {JSONException -> 0x004b, blocks: (B:3:0x0008, B:7:0x003f, B:28:0x00c9, B:30:0x00da, B:32:0x00ee, B:33:0x00f2, B:12:0x0052, B:14:0x006b, B:17:0x007d, B:19:0x0096, B:22:0x00a8, B:24:0x00b6, B:34:0x00fb), top: B:38:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ee A[Catch: JSONException -> 0x004b, TryCatch #0 {JSONException -> 0x004b, blocks: (B:3:0x0008, B:7:0x003f, B:28:0x00c9, B:30:0x00da, B:32:0x00ee, B:33:0x00f2, B:12:0x0052, B:14:0x006b, B:17:0x007d, B:19:0x0096, B:22:0x00a8, B:24:0x00b6, B:34:0x00fb), top: B:38:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    public final void a(@NotNull JSONObject jSONObject) {
        boolean zB;
        C0353x1 c0353x1;
        Intrinsics.checkNotNullParameter(jSONObject, "json");
        try {
            int i = jSONObject.getInt(LiveUpdateRequest.TYPE);
            this.h.w("type: " + i);
            a();
            WebView webView = this.j.get();
            b(i);
            if (this.f.a(i)) {
                a(i);
                return;
            }
            if (i != 4) {
                if (i == 26) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "dataObject");
                    Intrinsics.checkNotNullParameter(jSONObject2, "json");
                    zB = C0352x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.WEBVIEW_JS_ERRORS);
                    if (zB) {
                        this.d.a(F8.b(this.e, jSONObject2, this.g));
                    }
                } else if (i == 25) {
                    JSONObject jSONObject3 = jSONObject.getJSONObject("data");
                    Intrinsics.checkNotNullExpressionValue(jSONObject3, "dataObject");
                    Intrinsics.checkNotNullParameter(jSONObject3, "json");
                    zB = C0352x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.WEBVIEW_CUSTOM_ERRORS);
                    if (zB) {
                        this.d.a(F8.a(this.e, jSONObject3, this.g));
                    }
                } else if (i == 21) {
                    JSONObject jSONObject4 = jSONObject.getJSONObject("data");
                    Intrinsics.checkNotNullExpressionValue(jSONObject4, "dataObject");
                    zB = b(jSONObject4);
                } else if (webView != null) {
                    this.c.b(C0195h0.a.a(jSONObject, new C0218j3(webView)));
                } else {
                    zB = false;
                }
                if (zB) {
                    c0353x1 = this.f;
                    c0353x1.getClass();
                    if (C0353x1.c.contains(Integer.valueOf(i))) {
                        LinkedHashMap linkedHashMap = c0353x1.b;
                        Integer numValueOf = Integer.valueOf(i);
                        Integer num = (Integer) c0353x1.b.get(Integer.valueOf(i));
                        linkedHashMap.put(numValueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                    }
                }
            }
            JSONObject jSONObject5 = jSONObject.getJSONObject("data");
            Intrinsics.checkNotNullExpressionValue(jSONObject5, "dataObject");
            c(jSONObject5);
            zB = true;
            if (zB) {
                c0353x1 = this.f;
                c0353x1.getClass();
                if (C0353x1.c.contains(Integer.valueOf(i))) {
                    LinkedHashMap linkedHashMap2 = c0353x1.b;
                    Integer numValueOf2 = Integer.valueOf(i);
                    Integer num2 = (Integer) c0353x1.b.get(Integer.valueOf(i));
                    linkedHashMap2.put(numValueOf2, Integer.valueOf((num2 != null ? num2.intValue() : 0) + 1));
                }
            }
        } catch (JSONException e) {
            Q2.a(this.h, "Error while parsing " + jSONObject, e);
        }
    }

    public static final void a(A8 a8, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(a8, "this$0");
        Intrinsics.checkNotNullParameter(jSONObject, "$dataJsonObject");
        Activity activity = a8.i.get();
        if (activity != null) {
            a8.h.w("WebView PAGE_VIEW triggered");
            try {
                String string = jSONObject.getString(Constants.URL_ENCODING);
                AbstractC0124a abstractC0124a = a8.b;
                Intrinsics.checkNotNullExpressionValue(string, Constants.URL_ENCODING);
                abstractC0124a.a(activity, string);
            } catch (JSONException e) {
                Q2.a(a8.h, "Error while parsing " + jSONObject, e);
            }
        }
    }
}
