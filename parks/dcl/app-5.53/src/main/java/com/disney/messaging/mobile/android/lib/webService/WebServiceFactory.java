package com.disney.messaging.mobile.android.lib.webService;

import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.disney.messaging.mobile.android.lib.config.SettingsProvider;
import com.disney.messaging.mobile.android.lib.model.Token;
import com.disney.messaging.mobile.android.lib.webService.session.TokenProviders;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class WebServiceFactory {
    private final Retrofit retrofit;
    private final Map<Class<?>, Object> webServices = new ConcurrentHashMap();

    public WebServiceFactory(SettingsProvider settingsProvider) {
        this.retrofit = new Retrofit.Builder().baseUrl(settingsProvider.getEndpoint()).addConverterFactory(GsonConverterFactory.create(new GsonBuilder().registerTypeAdapter(Date.class, new JsonDeserializer<Date>() { // from class: com.disney.messaging.mobile.android.lib.webService.WebServiceFactory.2
            public Date deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
                return new Date(jsonElement.getAsLong());
            }
        }).create())).client(new OkHttpClient.Builder().addInterceptor(new Interceptor() { // from class: com.disney.messaging.mobile.android.lib.webService.WebServiceFactory.1
            public Response intercept(Interceptor.Chain chain) throws IOException {
                Request request = chain.request();
                LogInstrumentation.v("UM Lib", "Making " + request.method() + " call to " + request.url());
                Token token = TokenProviders.getTokenProvider().getToken();
                Request.Builder builderAddHeader = request.newBuilder().addHeader("Content-Type", "application/json").addHeader(AbstractCBLWebSocket.HEADER_AUTH, token.getToken_type() + " " + token.getAccess_token());
                Request requestBuild = builderAddHeader == null ? builderAddHeader.build() : OkHttp3Instrumentation.build(builderAddHeader);
                Response responseProceed = chain.proceed(requestBuild);
                LogInstrumentation.v("UM Lib", "Received " + responseProceed.code() + " response from " + requestBuild.method() + " to " + requestBuild.url());
                return responseProceed;
            }
        }).build()).build();
    }

    public <T> T getWebService(Class<T> cls) {
        T t = (T) this.webServices.get(cls);
        if (t != null) {
            return t;
        }
        T t2 = (T) this.retrofit.create(cls);
        this.webServices.put((Class<?>) cls, t2);
        return t2;
    }
}
