package com.disney.wdpro.queueit;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Instrumented
public class f {
    public static boolean IsTest = false;
    public static final MediaType JSON = MediaType.parse("application/json; charset=utf-8");
    private final String _customerId;
    private final String _enqueueKey;
    private final String _enqueueToken;
    private final String _eventOrAliasId;
    private final String _language;
    private final String _layoutName;
    private final g _queueITApiClientListener;
    private final String _sdkVersion;
    private final String _userAgent;
    private final String _userId;

    class a implements Callback {
        final Handler mainHandler;
        final /* synthetic */ Context val$context;

        /* JADX INFO: renamed from: com.disney.wdpro.queueit.f$a$a, reason: collision with other inner class name */
        class RunnableC0040a implements Runnable {
            final /* synthetic */ String val$message;

            RunnableC0040a(String str) {
                this.val$message = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this._queueITApiClientListener.b(this.val$message, 0);
            }
        }

        class b implements Runnable {
            final /* synthetic */ int val$code;
            final /* synthetic */ String val$errorMessage;

            b(String str, int i) {
                this.val$errorMessage = str;
                this.val$code = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this._queueITApiClientListener.b(this.val$errorMessage, this.val$code);
            }
        }

        class c implements Runnable {
            final /* synthetic */ String val$eventTargetUrl;
            final /* synthetic */ String val$queueId;
            final /* synthetic */ String val$queueItToken;
            final /* synthetic */ String val$queueUrl;
            final /* synthetic */ int val$queueUrlTtlInMinutes;

            c(String str, String str2, int i, String str3, String str4) {
                this.val$queueUrl = str;
                this.val$queueId = str2;
                this.val$queueUrlTtlInMinutes = i;
                this.val$eventTargetUrl = str3;
                this.val$queueItToken = str4;
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this._queueITApiClientListener.a(this.val$queueId, p.d(this.val$queueUrl, f.this._userId) ? p.b(this.val$queueUrl, f.this._userId).toString() : this.val$queueUrl, this.val$queueUrlTtlInMinutes, this.val$eventTargetUrl, this.val$queueItToken);
            }
        }

        class d implements Runnable {
            final /* synthetic */ String val$body;

            d(String str) {
                this.val$body = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this._queueITApiClientListener.b("Server did not return valid JSON: " + this.val$body, 0);
            }
        }

        a(Context context) {
            this.val$context = context;
            this.mainHandler = new Handler(context.getMainLooper());
        }

        public void onFailure(Call call, IOException iOException) {
            this.mainHandler.post(new RunnableC0040a(iOException.toString()));
        }

        public void onResponse(Call call, Response response) throws IOException {
            a aVar;
            if (!response.isSuccessful()) {
                this.mainHandler.post(new b(String.format("%s %s", response.message(), response.body().string()), response.code()));
                return;
            }
            String strString = response.body().string();
            try {
                JSONObject jSONObject = new JSONObject(strString);
                String strJ = f.this.j(jSONObject, "QueueId");
                String strJ2 = f.this.j(jSONObject, "QueueUrl");
                int i = f.this.i(jSONObject, "QueueUrlTTLInMinutes");
                String strJ3 = f.this.j(jSONObject, "EventTargetUrl");
                String strJ4 = f.this.j(jSONObject, "QueueitToken");
                aVar = this;
                try {
                    this.mainHandler.post(aVar.new c(strJ2, strJ, i, strJ3, strJ4));
                } catch (JSONException unused) {
                    aVar.mainHandler.post(aVar.new d(strString));
                }
            } catch (JSONException unused2) {
                aVar = this;
            }
        }
    }

    public f(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, g gVar) {
        this._customerId = str;
        this._eventOrAliasId = str2;
        this._userId = str3;
        this._userAgent = str4;
        this._sdkVersion = str5;
        this._layoutName = str6;
        this._language = str7;
        this._enqueueToken = str8;
        this._enqueueKey = str9;
        this._queueITApiClientListener = gVar;
    }

    private URL e() {
        return new HttpUrl.Builder().scheme("https").host(String.format(IsTest ? "%s.test.queue-it.net" : "%s.queue-it.net", this._customerId)).addPathSegments(String.format("api/mobileapp/queue/%s/%s/enqueue", this._customerId, this._eventOrAliasId)).addQueryParameter("userId", this._userId).build().url();
    }

    private static String f(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat.format(date);
    }

    private JSONObject g() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("userId", this._userId);
            jSONObject.put("userAgent", this._userAgent);
            jSONObject.put("sdkVersion", this._sdkVersion);
            if (!TextUtils.isEmpty(this._layoutName)) {
                jSONObject.put("layoutName", this._layoutName);
            }
            if (!TextUtils.isEmpty(this._language)) {
                jSONObject.put("language", this._language);
            }
            if (!TextUtils.isEmpty(this._enqueueToken)) {
                jSONObject.put("enqueueToken", this._enqueueToken);
            }
            if (!TextUtils.isEmpty(this._enqueueKey)) {
                jSONObject.put("enqueueKey", this._enqueueKey);
            }
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int i(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return 0;
        }
        return jSONObject.optInt(str, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String j(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str, null);
    }

    public void h(Context context) {
        URL urlE = e();
        OkHttpClient okHttpClient = new OkHttpClient();
        JSONObject jSONObjectG = g();
        String string = jSONObjectG == null ? jSONObjectG.toString() : JSONObjectInstrumentation.toString(jSONObjectG);
        RequestBody requestBodyCreate = RequestBody.create(JSON, string);
        LogInstrumentation.v("QueueITApiClient", "API call " + f(Calendar.getInstance().getTime()) + ": " + urlE.toString() + ": " + string);
        Request.Builder builderPost = new Request.Builder().url(urlE).post(requestBodyCreate);
        OkHttp3Instrumentation.newCall(okHttpClient, builderPost == null ? builderPost.build() : OkHttp3Instrumentation.build(builderPost)).enqueue(new a(context));
    }
}
