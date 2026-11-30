package ri0;

import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\bB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000f¨\u0006\u0010"}, d2 = {"Lri0/b;", "Lokhttp3/Interceptor;", "Lokhttp3/logging/HttpLoggingInterceptor;", "httpLoggingInterceptor", "<init>", "(Lokhttp3/logging/HttpLoggingInterceptor;)V", "Lokhttp3/logging/HttpLoggingInterceptor$Level;", MyPlansAnalytics.ACTION_STACK_LEVEL, "a", "(Lokhttp3/logging/HttpLoggingInterceptor$Level;)Lri0/b;", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "Lokhttp3/logging/HttpLoggingInterceptor;", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b implements Interceptor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final HttpLoggingInterceptor httpLoggingInterceptor;

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u0000 \t2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b*\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cH\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010\"\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020 H\u0096\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u001cH\u0096\u0001¢\u0006\u0004\b$\u0010\u001eJ \u0010%\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020 H\u0096\u0001¢\u0006\u0004\b%\u0010#J\u0010\u0010&\u001a\u00020\u001cH\u0096\u0001¢\u0006\u0004\b&\u0010\u001eJ \u0010'\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020 H\u0096\u0001¢\u0006\u0004\b'\u0010#R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010(R\u0017\u0010,\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0012R\u0017\u0010/\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b)\u0010.¨\u00060"}, d2 = {"Lri0/b$a;", "Lokhttp3/Interceptor$Chain;", "realChain", "<init>", "(Lokhttp3/Interceptor$Chain;)V", "Lokhttp3/RequestBody;", "c", "(Lokhttp3/RequestBody;)Lokhttp3/RequestBody;", "Lokhttp3/ResponseBody;", "d", "(Lokhttp3/ResponseBody;)Lokhttp3/ResponseBody;", "", "contentLength", "", "a", "(J)Ljava/lang/String;", "Lokhttp3/Request;", "request", "()Lokhttp3/Request;", "Lokhttp3/Response;", "proceed", "(Lokhttp3/Request;)Lokhttp3/Response;", "Lokhttp3/Connection;", "connection", "()Lokhttp3/Connection;", "Lokhttp3/Call;", "call", "()Lokhttp3/Call;", "", "connectTimeoutMillis", "()I", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "withConnectTimeout", "(ILjava/util/concurrent/TimeUnit;)Lokhttp3/Interceptor$Chain;", "readTimeoutMillis", "withReadTimeout", "writeTimeoutMillis", "withWriteTimeout", "Lokhttp3/Interceptor$Chain;", "b", "Lokhttp3/Request;", "getRealRequest", "realRequest", "Lokhttp3/Response;", "()Lokhttp3/Response;", "realResponse", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Instrumented
    public static final class a implements Interceptor.Chain {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final Interceptor.Chain realChain;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final Request realRequest;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final Response realResponse;

        public a(@NotNull Interceptor.Chain chain) {
            Intrinsics.checkNotNullParameter(chain, "realChain");
            this.realChain = chain;
            Request request = chain.request();
            this.realRequest = request;
            this.realResponse = chain.proceed(request);
        }

        private final String a(long contentLength) {
            return "Body omitted due to (Content-Length: " + contentLength + ")";
        }

        private final RequestBody c(RequestBody requestBody) {
            Long lValueOf = requestBody != null ? Long.valueOf(requestBody.contentLength()) : null;
            if (lValueOf == null) {
                return requestBody;
            }
            long jLongValue = lValueOf.longValue();
            return (0 > jLongValue || jLongValue >= 4001) ? RequestBody.Companion.create$default(RequestBody.Companion, a(requestBody.contentLength()), (MediaType) null, 1, (Object) null) : requestBody;
        }

        private final ResponseBody d(ResponseBody responseBody) {
            Long lValueOf = responseBody != null ? Long.valueOf(responseBody.contentLength()) : null;
            if (lValueOf == null) {
                return ResponseBody.Companion.create$default(ResponseBody.Companion, "Empty body", (MediaType) null, 1, (Object) null);
            }
            long jLongValue = lValueOf.longValue();
            return (0 > jLongValue || jLongValue >= 4001) ? ResponseBody.Companion.create$default(ResponseBody.Companion, a(responseBody.contentLength()), (MediaType) null, 1, (Object) null) : responseBody;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Response getRealResponse() {
            return this.realResponse;
        }

        @NotNull
        public Call call() {
            return this.realChain.call();
        }

        public int connectTimeoutMillis() {
            return this.realChain.connectTimeoutMillis();
        }

        @Nullable
        public Connection connection() {
            return this.realChain.connection();
        }

        @NotNull
        public Response proceed(@NotNull Request request) {
            Intrinsics.checkNotNullParameter(request, "request");
            Response.Builder builderNewBuilder = this.realResponse.newBuilder();
            ResponseBody responseBodyD = d(this.realResponse.body());
            return (builderNewBuilder == null ? builderNewBuilder.body(responseBodyD) : OkHttp3Instrumentation.body(builderNewBuilder, responseBodyD)).build();
        }

        public int readTimeoutMillis() {
            return this.realChain.readTimeoutMillis();
        }

        @NotNull
        public Request request() {
            Request.Builder builderMethod = this.realRequest.newBuilder().method(this.realRequest.method(), c(this.realRequest.body()));
            return builderMethod == null ? builderMethod.build() : OkHttp3Instrumentation.build(builderMethod);
        }

        @NotNull
        public Interceptor.Chain withConnectTimeout(int timeout, @NotNull TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            return this.realChain.withConnectTimeout(timeout, unit);
        }

        @NotNull
        public Interceptor.Chain withReadTimeout(int timeout, @NotNull TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            return this.realChain.withReadTimeout(timeout, unit);
        }

        @NotNull
        public Interceptor.Chain withWriteTimeout(int timeout, @NotNull TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            return this.realChain.withWriteTimeout(timeout, unit);
        }

        public int writeTimeoutMillis() {
            return this.realChain.writeTimeoutMillis();
        }
    }

    public b(@NotNull HttpLoggingInterceptor httpLoggingInterceptor) {
        Intrinsics.checkNotNullParameter(httpLoggingInterceptor, "httpLoggingInterceptor");
        this.httpLoggingInterceptor = httpLoggingInterceptor;
    }

    @NotNull
    public final b a(@NotNull HttpLoggingInterceptor.Level level) {
        Intrinsics.checkNotNullParameter(level, MyPlansAnalytics.ACTION_STACK_LEVEL);
        this.httpLoggingInterceptor.level(level);
        return this;
    }

    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        a aVar = new a(chain);
        this.httpLoggingInterceptor.intercept(aVar);
        return aVar.getRealResponse();
    }

    public /* synthetic */ b(HttpLoggingInterceptor httpLoggingInterceptor, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new HttpLoggingInterceptor((HttpLoggingInterceptor.Logger) null, 1, (DefaultConstructorMarker) null) : httpLoggingInterceptor);
    }
}
