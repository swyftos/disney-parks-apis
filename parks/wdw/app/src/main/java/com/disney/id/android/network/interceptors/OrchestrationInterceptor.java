package com.disney.id.android.network.interceptors;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.utilities.GsonUtils;
import com.disney.id.android.network.Error;
import com.disney.id.android.network.OrchestrationResponse;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/network/interceptors/OrchestrationInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "validateResponse", "response", "handleOrchestrationErrors", C4Constants.LogDomain.DEFAULT, "responseBody", "Lokhttp3/ResponseBody;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class OrchestrationInterceptor implements Interceptor {

    @NotNull
    private static final String TAG = "OrchestrationInterceptor";

    @Inject
    public Stumper stumper;
    public static final int $stable = 8;

    private final void handleOrchestrationErrors(ResponseBody responseBody) {
        Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
        String strString = responseBody != null ? responseBody.string() : null;
        try {
            List<Error> errors = ((OrchestrationResponse) (gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.fromJson(strString, OrchestrationResponse.class) : GsonInstrumentation.fromJson(gsonCreateStandardGson$default, strString, OrchestrationResponse.class))).getErrors();
            if (errors != null) {
                errors.isEmpty();
            }
        } catch (Exception e) {
            Stumper.Companion.e$default(Stumper.INSTANCE, TAG, "Exception  " + e.getMessage(), null, null, 12, null);
        }
    }

    private final Response validateResponse(Response response) {
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody.contentLength() == 0) {
            ResponseBody responseBodyCreate = ResponseBody.Companion.create("{}", responseBodyBody.contentType());
            responseBodyBody.close();
            Response.Builder builderNewBuilder = response.newBuilder();
            return (builderNewBuilder == null ? builderNewBuilder.body(responseBodyCreate) : OkHttp3Instrumentation.body(builderNewBuilder, responseBodyCreate)).build();
        }
        String strString = responseBodyBody.string();
        responseBodyBody.close();
        ResponseBody responseBodyCreate2 = ResponseBody.Companion.create(strString, responseBodyBody.contentType());
        Response.Builder builderNewBuilder2 = response.newBuilder();
        return (builderNewBuilder2 == null ? builderNewBuilder2.body(responseBodyCreate2) : OkHttp3Instrumentation.body(builderNewBuilder2, responseBodyCreate2)).build();
    }

    @NotNull
    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return validateResponse(chain.proceed(chain.request()));
    }

    public final void setStumper$IdentitySDK_release(@NotNull Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }
}
