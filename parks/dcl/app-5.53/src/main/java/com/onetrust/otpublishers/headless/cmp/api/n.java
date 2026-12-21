package com.onetrust.otpublishers.headless.cmp.api;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import com.twilio.voice.EventKeys;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public final class n extends Lambda implements Function0<Unit> {
    public final /* synthetic */ p a;
    public final /* synthetic */ OTPublishersHeadlessSDK b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ OTCallback d;

    public static final class a implements Callback<String> {
        public final /* synthetic */ p a;
        public final /* synthetic */ OTPublishersHeadlessSDK b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ OTCallback d;

        public a(p pVar, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, boolean z, OTCallback oTCallback) {
            this.a = pVar;
            this.b = oTPublishersHeadlessSDK;
            this.c = z;
            this.d = oTCallback;
        }

        public final void onFailure(Call<String> call, Throwable th) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(th, "t");
            OTLogger.c("NetworkRequestHandler", "UCP API Failed :  " + th.getMessage());
            this.d.onFailure(new OTResponse(OTResponseType.OT_ERROR, 18, "failed to fetch OT UCP data", ""));
        }

        public final void onResponse(Call<String> call, Response<String> response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                if (p.a(this.a, response)) {
                    OTResponse oTResponse = new OTResponse(OTResponseType.OT_SUCCESS, 1, "UCP Data fetch successful", (String) response.body());
                    new com.onetrust.otpublishers.headless.cmp.b(this.a.a).a(this.b, (String) response.body(), this.c);
                    this.d.onSuccess(oTResponse);
                    return;
                }
                ResponseBody responseBodyErrorBody = response.errorBody();
                String strString = responseBodyErrorBody != null ? responseBodyErrorBody.string() : null;
                if (strString == null) {
                    strString = "Unknown error";
                }
                OTLogger.c("OTCMP", "UCP Data fetch failed:  " + strString);
                this.d.onFailure(new OTResponse(OTResponseType.OT_ERROR, 18, strString, ""));
            } catch (Exception e) {
                OTLogger.c("OTCMP", "Error while fetching UCP data:  " + e.getMessage());
                this.d.onFailure(new OTResponse(OTResponseType.OT_ERROR, 18, "failed to fetch OT UCP data", ""));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, boolean z, OTCallback oTCallback) {
        super(0);
        this.a = pVar;
        this.b = oTPublishersHeadlessSDK;
        this.c = z;
        this.d = oTCallback;
    }

    public final void a() {
        this.a.a();
        OTLogger.a("OTCMP", 3, "UCP: checkConsentAndFetchUi completed, proceeding with UCP data fetch");
        String str = com.onetrust.otpublishers.headless.cmp.h.b;
        Intrinsics.checkNotNullParameter(str, "environment");
        String strReplace = "https://mobile-data.onetrust.io/cfw/cmp/v1/uc-purposes";
        Intrinsics.checkNotNullParameter("https://mobile-data.onetrust.io/cfw/cmp/v1/uc-purposes", EventKeys.URL);
        if (str.length() != 0 && (StringsKt.equals(str, "dev", true) || StringsKt.equals(str, "qa", true))) {
            strReplace = StringsKt.replace("https://mobile-data.onetrust.io/cfw/cmp/v1/uc-purposes", ".io", ".dev", true);
        }
        OTLogger.a("OTCMP", 3, "UCP API called ");
        Retrofit.Builder builderAddConverterFactory = new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io").addConverterFactory(ScalarsConverterFactory.create());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        final p pVar = this.a;
        builder.addInterceptor(new Interceptor() { // from class: com.onetrust.otpublishers.headless.cmp.api.n$$ExternalSyntheticLambda0
            public final okhttp3.Response intercept(Interceptor.Chain chain) {
                return n.a(pVar, chain);
            }
        });
        Call<String> callA = ((q) builderAddConverterFactory.client(builder.build()).build().create(q.class)).a(strReplace);
        if (callA != null) {
            callA.enqueue(new a(this.a, this.b, this.c, this.d));
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.INSTANCE;
    }

    public static final okhttp3.Response a(p pVar, Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(pVar, "this$0");
        Request request = chain.request();
        Intrinsics.checkNotNull(request);
        Request.Builder builderA = pVar.a(request, false);
        builderA.method(request.method(), request.body());
        Request requestBuild = OkHttp3Instrumentation.build(builderA);
        Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
        return chain.proceed(requestBuild);
    }
}
