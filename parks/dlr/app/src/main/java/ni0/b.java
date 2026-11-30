package ni0;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.salesforce.android.smi.common.api.Result;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.HttpException;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\bJ#\u0010\u0012\u001a\u00020\u00062\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0011\u001a\u00020\tH\u0004¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lni0/b;", "Lokhttp3/Interceptor;", "<init>", "()V", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "b", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "Lokhttp3/Request;", "request", "", "c", "(Lokhttp3/Request;)Z", "intercept", "Lcom/salesforce/android/smi/common/api/Result;", "result", "originalRequest", "a", "(Lcom/salesforce/android/smi/common/api/Result;Lokhttp3/Request;)Lokhttp3/Response;", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Instrumented
public abstract class b implements Interceptor {
    @NotNull
    protected final Response a(@NotNull Result<?> result, @NotNull Request originalRequest) {
        String strMessage;
        Protocol protocol;
        ResponseBody responseBodyCreate$default;
        retrofit2.Response response;
        retrofit2.Response response2;
        Response responseRaw;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(originalRequest, "originalRequest");
        Result.Error error = result instanceof Result.Error ? (Result.Error) result : null;
        Exception exception = error != null ? error.getException() : null;
        HttpException httpException = exception instanceof HttpException ? (HttpException) exception : null;
        int iCode = httpException != null ? httpException.code() : 400;
        if (httpException == null || (strMessage = httpException.message()) == null) {
            strMessage = "Unknown error occurred";
        }
        if (httpException == null || (response2 = httpException.response()) == null || (responseRaw = response2.raw()) == null || (protocol = responseRaw.protocol()) == null) {
            protocol = Protocol.HTTP_1_1;
        }
        if (httpException == null || (response = httpException.response()) == null || (responseBodyCreate$default = response.errorBody()) == null) {
            responseBodyCreate$default = ResponseBody.Companion.create$default(ResponseBody.Companion, strMessage, (MediaType) null, 1, (Object) null);
        }
        Response.Builder builderMessage = new Response.Builder().request(originalRequest).code(iCode).message(strMessage);
        return (builderMessage == null ? builderMessage.body(responseBodyCreate$default) : OkHttp3Instrumentation.body(builderMessage, responseBodyCreate$default)).protocol(protocol).build();
    }

    @NotNull
    public Response b(@NotNull Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return chain.proceed(chain.request());
    }

    public boolean c(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return false;
    }

    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        return !c(request) ? chain.proceed(request) : b(chain);
    }
}
