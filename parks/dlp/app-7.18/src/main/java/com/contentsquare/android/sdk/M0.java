package com.contentsquare.android.sdk;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.Contentsquare;
import com.contentsquare.android.R;
import com.contentsquare.android.api.model.Transaction;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import com.contentsquare.android.internal.features.webviewbridge.assets.WebViewAsset;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nCsJavaScriptInterface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CsJavaScriptInterface.kt\ncom/contentsquare/android/internal/features/webviewbridge/CsJavaScriptInterface\n+ 2 Json.kt\nkotlinx/serialization/json/Json\n*L\n1#1,322:1\n96#2:323\n*S KotlinDebug\n*F\n+ 1 CsJavaScriptInterface.kt\ncom/contentsquare/android/internal/features/webviewbridge/CsJavaScriptInterface\n*L\n205#1:323\n*E\n"})
public final class M0 {

    @NotNull
    public final WebView a;
    public final long b;

    @NotNull
    public final G8 c;

    @NotNull
    public final Function0<com.contentsquare.android.internal.features.webviewbridge.assets.a> d;

    @NotNull
    public final Function0<C8> e;

    @NotNull
    public final Function0<PreferencesStore> f;

    @NotNull
    public final K8 g;

    @NotNull
    public final Handler h;

    @NotNull
    public final Logger i;
    public final Context j;

    @Nullable
    public A8 k;

    @Nullable
    public N8 l;

    public M0() {
        throw null;
    }

    public M0(WebView webView, long j, H8 h8, S8.a aVar, S8.b bVar, Function0 function0, K8 k8, Handler handler) {
        Logger logger = new Logger("CsJavaScriptInterface");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(h8, "webViewEventProcessorsFactory");
        Intrinsics.checkNotNullParameter(aVar, "webViewAssetsProcessor");
        Intrinsics.checkNotNullParameter(bVar, "transformerModeFactory");
        Intrinsics.checkNotNullParameter(function0, "preferencesStore");
        Intrinsics.checkNotNullParameter(k8, "webViewJsExecutor");
        Intrinsics.checkNotNullParameter(handler, "mainThreadHandler");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = webView;
        this.b = j;
        this.c = h8;
        this.d = aVar;
        this.e = bVar;
        this.f = function0;
        this.g = k8;
        this.h = handler;
        this.i = logger;
        this.j = webView.getContext().getApplicationContext();
    }

    public final boolean a() {
        PreferencesStore preferencesStore = (PreferencesStore) this.f.invoke();
        boolean z = preferencesStore != null ? preferencesStore.getBoolean(PreferencesKey.IS_OPT_OUT, false) : false;
        PreferencesStore preferencesStore2 = (PreferencesStore) this.f.invoke();
        boolean z2 = preferencesStore2 != null ? preferencesStore2.getBoolean(PreferencesKey.TRACKING_ENABLE, false) : false;
        PreferencesStore preferencesStore3 = (PreferencesStore) this.f.invoke();
        boolean z3 = preferencesStore3 != null ? preferencesStore3.getBoolean(PreferencesKey.FORGET_ME, false) : false;
        PreferencesStore preferencesStore4 = (PreferencesStore) this.f.invoke();
        return (z || !z2 || z3 || (preferencesStore4 != null ? preferencesStore4.getBoolean(PreferencesKey.PAUSE_TRACKING, false) : false)) ? false : true;
    }

    @Nullable
    public final A8 b() {
        Activity activity;
        A8 a8 = this.k;
        if (a8 != null) {
            return a8;
        }
        Object tag = this.a.getTag(R.string.contentsquare_react_native_web_view_activity_tag);
        if (tag instanceof Activity) {
            activity = (Activity) tag;
        } else if (this.a.getContext() instanceof Activity) {
            tag = this.a.getContext();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type android.app.Activity");
            activity = (Activity) tag;
        } else {
            activity = null;
        }
        if (activity == null) {
            return null;
        }
        A8 a8A = this.c.a(this.a, activity);
        this.k = a8A;
        return a8A;
    }

    @JavascriptInterface
    @NotNull
    public final String getAssetTransformerMode() {
        return ((C8) this.e.invoke()).name();
    }

    @JavascriptInterface
    public final int getVersion() {
        return 2;
    }

    @JavascriptInterface
    public final void onWebviewTrackingReady() {
        this.i.d("onWebViewTrackingReady");
        if (a()) {
            this.h.post(new Runnable() { // from class: com.contentsquare.android.sdk.M0$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    M0.a(this.f$0);
                }
            });
        }
    }

    @JavascriptInterface
    public final void optIn() {
        this.i.d("optIn triggered");
        Contentsquare.optIn(this.j);
    }

    @JavascriptInterface
    public final void optOut() {
        this.i.d("optOut triggered");
        Contentsquare.optOut(this.j);
    }

    @JavascriptInterface
    public final void sendAssets(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "jsonAssets");
        try {
            Json.Default r0 = Json.Default;
            r0.getSerializersModule();
            List<WebViewAsset> list = (List) r0.decodeFromString(new ArrayListSerializer(WebViewAsset.Companion.serializer()), str);
            PreferencesStore preferencesStore = (PreferencesStore) this.f.invoke();
            if (preferencesStore != null) {
                boolean z = preferencesStore.getBoolean(PreferencesKey.IS_OPT_OUT, false);
                com.contentsquare.android.internal.features.webviewbridge.assets.a aVar = (com.contentsquare.android.internal.features.webviewbridge.assets.a) this.d.invoke();
                if (aVar != null) {
                    aVar.a(list, str2, z);
                }
            }
        } catch (SerializationException e) {
            Q2.a(this.i, "Json Error while parsing " + str, e);
        }
    }

    @JavascriptInterface
    public final void sendDynamicVar(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "value");
        try {
            long j = Long.parseLong(str2);
            this.i.d("Receiving Dvar, with key = " + str + ", value(int) = " + j);
            Contentsquare.send(str, j);
        } catch (NumberFormatException unused) {
            this.i.d("Receiving Dvar, with key = " + str + ", value(String) = " + str2);
            Contentsquare.send(str, str2);
        }
    }

    @JavascriptInterface
    public final void sendEvent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "obj");
        this.i.d("sendEvent triggered: " + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            A8 a8B = b();
            if (a8B != null) {
                a8B.a(jSONObject);
            }
        } catch (JSONException e) {
            Q2.a(this.i, "Error while parsing " + str, e);
        }
    }

    @JavascriptInterface
    public final void sendLog(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "obj");
        this.i.d("sendLog triggered: " + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("message");
            String string2 = jSONObject.getString("errorCode");
            String string3 = jSONObject.getString("level");
            A8 a8B = b();
            if (a8B != null) {
                Intrinsics.checkNotNullExpressionValue(string3, "level");
                a8B.a(string, string2, string3);
            }
        } catch (JSONException e) {
            Q2.a(this.i, "Error while parsing " + str, e);
        }
    }

    @JavascriptInterface
    public final void sendNativeSREvent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, DatabaseConstants.EVENT_FIELD);
        try {
            this.i.d("sendNativeSREvent triggered: " + str);
            JSONObject jSONObject = new JSONObject(str);
            N8 n8A = this.l;
            if (n8A == null) {
                n8A = this.c.a();
                this.l = n8A;
            }
            if (n8A != null) {
                n8A.a(jSONObject);
            }
        } catch (JSONException e) {
            Q2.a(this.i, "Json Error while parsing " + str, e);
        }
    }

    @JavascriptInterface
    public final void sendSREvent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, DatabaseConstants.EVENT_FIELD);
        this.i.d("sendSrEvent triggered: " + str);
        C5 c5 = C5.k;
        if (c5 != null) {
            O8 o8 = new O8(str, this.b);
            Intrinsics.checkNotNullParameter(o8, DatabaseConstants.EVENT_FIELD);
            c5.d.a(o8);
        }
    }

    @JavascriptInterface
    public final void sendTransaction(@Nullable String str, float f, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str2, "currency");
        this.i.d("Receiving transaction, with id = " + str + ", value(float) = " + f + ", currency = " + str2);
        Transaction.TransactionBuilder transactionBuilderBuilder = Transaction.INSTANCE.builder(f, str2);
        if (str != null) {
            transactionBuilderBuilder.id(str);
        }
        Contentsquare.send(transactionBuilderBuilder.build());
    }

    public static final void a(M0 m0) {
        Intrinsics.checkNotNullParameter(m0, "this$0");
        m0.g.a();
        if (C5.k != null) {
            m0.i.d("onWebViewTrackingReady => startSR");
            m0.g.b();
        }
    }
}
