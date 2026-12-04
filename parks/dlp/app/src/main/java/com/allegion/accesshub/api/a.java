package com.allegion.accesshub.api;

import com.allegion.accesshub.exceptions.AlMAHException;
import com.allegion.accesshub.exceptions.AlNetworkException;
import com.allegion.accesshub.interfaces.IAlConfig;
import com.allegion.logging.AlLog;
import com.appdynamics.eumagent.runtime.networkrequests.OkHttp3;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
final class a implements Interceptor {
    final /* synthetic */ IAlConfig a;

    a(IAlConfig iAlConfig) {
        this.a = iAlConfig;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final Response intercept(Interceptor.Chain chain) throws AlMAHException, TypeCastException {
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
            Intrinsics.checkExpressionValueIsNotNull(builderNewBuilder, "builder");
            AlMAHApiService alMAHApiService = AlMAHApiService.INSTANCE;
            Intrinsics.checkExpressionValueIsNotNull(requestBuild, "request");
            alMAHHeaderBuilder.headerBuilder(builderNewBuilder, alMAHApiService.determineHeaders$AccessHub_prodRelease(requestBuild), requestBodyBody == null ? null : buffer.readUtf8(), this.a);
            OkHttp3.Request.Builder.build.Enter(builderNewBuilder);
            Response responseProceed = chain.proceed(builderNewBuilder.build());
            Intrinsics.checkExpressionValueIsNotNull(responseProceed, "response");
            alMAHApiService.a(responseProceed, this.a);
            return responseProceed;
        } catch (AlMAHException e) {
            AlLog.e(e);
            throw new AlNetworkException(e);
        }
    }
}
