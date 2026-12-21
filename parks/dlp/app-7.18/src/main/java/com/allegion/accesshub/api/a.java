package com.allegion.accesshub.api;

import com.allegion.accesshub.exceptions.AlMAHException;
import com.allegion.accesshub.exceptions.AlNetworkException;
import com.allegion.accesshub.interfaces.HubConfiguration;
import com.allegion.logging.AlLog;
import com.appdynamics.eumagent.runtime.networkrequests.OkHttp3;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
final class a implements Interceptor {
    final /* synthetic */ HubConfiguration a;

    a(HubConfiguration hubConfiguration) {
        this.a = hubConfiguration;
    }

    public final Response intercept(Interceptor.Chain chain) throws AlMAHException {
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        Request.Builder builderNewBuilder2 = chain.request().newBuilder();
        OkHttp3.Request.Builder.build.Enter(builderNewBuilder2);
        Request requestBuild = builderNewBuilder2.build();
        Request.Builder builderNewBuilder3 = requestBuild.newBuilder();
        OkHttp3.Request.Builder.build.Enter(builderNewBuilder3);
        RequestBody requestBodyBody = builderNewBuilder3.build().body();
        Buffer buffer = new Buffer();
        if (requestBodyBody != null) {
            requestBodyBody.writeTo(buffer);
        }
        builderNewBuilder.removeHeader("AlHeader");
        try {
            AlMAHHeaderBuilder alMAHHeaderBuilder = AlMAHHeaderBuilder.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "builder");
            AlMAHAPIService alMAHAPIService = AlMAHAPIService.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(requestBuild, "request");
            alMAHHeaderBuilder.headerBuilder(builderNewBuilder, alMAHAPIService.determineHeaders$AccessHub_prodRelease(requestBuild), requestBodyBody == null ? null : buffer.readUtf8(), this.a);
            OkHttp3.Request.Builder.build.Enter(builderNewBuilder);
            Response responseProceed = chain.proceed(builderNewBuilder.build());
            Intrinsics.checkNotNullExpressionValue(responseProceed, "response");
            AlMAHAPIService.access$validateResponseHeaders(alMAHAPIService, responseProceed, this.a);
            return responseProceed;
        } catch (AlMAHException e) {
            AlLog.e(e);
            throw new AlNetworkException(e);
        }
    }
}
