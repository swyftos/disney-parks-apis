package com.go.disney.disneycruise.network.interceptors;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.data.model.ResponseData;
import com.go.disney.disneycruise.util.ResponseErrorHelper;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: ResponseErrorInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J0\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/network/interceptors/ResponseErrorInterceptor;", "Lokhttp3/Interceptor;", "responseErrorHelper", "Lcom/go/disney/disneycruise/util/ResponseErrorHelper;", "<init>", "(Lcom/go/disney/disneycruise/util/ResponseErrorHelper;)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "saveResponseData", "", "correlationId", "", "responseBody", "responseCode", "encodedPath", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class ResponseErrorInterceptor implements Interceptor {
    private ResponseErrorHelper responseErrorHelper;

    @Inject
    public ResponseErrorInterceptor(ResponseErrorHelper responseErrorHelper) {
        Intrinsics.checkNotNullParameter(responseErrorHelper, "responseErrorHelper");
        this.responseErrorHelper = responseErrorHelper;
    }

    public Response intercept(Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Response responseProceed = chain.proceed(chain.request());
        ResponseBody responseBodyBody = responseProceed.body();
        String json = "";
        if (responseBodyBody != null && StringsKt.contains$default(String.valueOf(responseBodyBody.contentType()), "application/json", false, 2, (Object) null)) {
            String strString = responseBodyBody.string();
            Response.Builder builderNewBuilder = responseProceed.newBuilder();
            ResponseBody.Companion companion = ResponseBody.Companion;
            byte[] bytes = strString.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            ResponseBody responseBodyCreate = companion.create(bytes, responseBodyBody.contentType());
            responseProceed = (builderNewBuilder == null ? builderNewBuilder.body(responseBodyCreate) : OkHttp3Instrumentation.body(builderNewBuilder, responseBodyCreate)).build();
            json = GsonInstrumentation.toJson(new Gson(), strString);
        }
        saveResponseData(responseProceed.request().headers().get(WebConstants.CORRELATION_ID_KEY), json, String.valueOf(responseProceed.code()), responseProceed.request().url().toString());
        return responseProceed;
    }

    private final void saveResponseData(String correlationId, String responseBody, String responseCode, String encodedPath) {
        this.responseErrorHelper.saveResponseData(correlationId, new ResponseData(correlationId, responseCode, responseBody, encodedPath));
    }
}
