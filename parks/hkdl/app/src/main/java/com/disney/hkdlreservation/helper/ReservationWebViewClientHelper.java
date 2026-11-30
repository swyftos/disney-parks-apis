package com.disney.hkdlreservation.helper;

import android.webkit.WebViewClient;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Instrumented
public class ReservationWebViewClientHelper extends WebViewClient {
    OkHttpClient client = new OkHttpClient().newBuilder().connectTimeout(60000, TimeUnit.SECONDS).cookieJar(new CookieJar() { // from class: com.disney.hkdlreservation.helper.ReservationWebViewClientHelper.1
        public List<Cookie> loadForRequest(HttpUrl httpUrl) {
            ArrayList arrayList = new ArrayList(1);
            if (ReservationWebViewClientHelper.this.createNonPersistentCookie() != null) {
                arrayList.add(ReservationWebViewClientHelper.this.createNonPersistentCookie());
            }
            return arrayList;
        }

        public void saveFromResponse(HttpUrl httpUrl, List<Cookie> list) {
        }
    }).build();
    String cookiesDomain;
    String cookiesName;
    String cookiesValue;

    /* JADX INFO: Access modifiers changed from: private */
    public Cookie createNonPersistentCookie() {
        if (this.cookiesDomain == null || this.cookiesName == null || this.cookiesValue == null) {
            return null;
        }
        return new Cookie.Builder().domain(this.cookiesDomain).path("/").name(this.cookiesName).value(this.cookiesValue).httpOnly().secure().build();
    }

    public Call doGetRequest(String str, Callback callback) {
        Request.Builder builderAddHeader = new Request.Builder().url(str).addHeader("Accept-Language", "en-US");
        Request requestBuild = builderAddHeader == null ? builderAddHeader.build() : OkHttp3Instrumentation.build(builderAddHeader);
        OkHttpClient okHttpClient = this.client;
        Call callNewCall = okHttpClient == null ? okHttpClient.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClient, requestBuild);
        callNewCall.enqueue(callback);
        return callNewCall;
    }

    public void init(String str, String str2, String str3) {
        this.cookiesDomain = str;
        this.cookiesName = str2;
        this.cookiesValue = str3;
    }
}
