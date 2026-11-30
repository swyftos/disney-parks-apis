package retrofit2;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.util.Objects;
import okhttp3.Headers;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.ResponseBody;
import org.bouncycastle.asn1.x509.DisplayText;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Instrumented
public final class Response<T> {
    private final T body;
    private final ResponseBody errorBody;
    private final okhttp3.Response rawResponse;

    private Response(okhttp3.Response response, T t, ResponseBody responseBody) {
        this.rawResponse = response;
        this.body = t;
        this.errorBody = responseBody;
    }

    public static <T> Response<T> error(int i, ResponseBody responseBody) {
        Objects.requireNonNull(responseBody, "body == null");
        if (i >= 400) {
            okhttp3.Response.Builder builderProtocol = OkHttp3Instrumentation.body(new okhttp3.Response.Builder(), new OkHttpCall.NoContentResponseBody(responseBody.contentType(), responseBody.contentLength())).code(i).message("Response.error()").protocol(Protocol.HTTP_1_1);
            Request.Builder builderUrl = new Request.Builder().url("http://localhost/");
            return error(responseBody, builderProtocol.request(builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl)).build());
        }
        throw new IllegalArgumentException("code < 400: " + i);
    }

    public static <T> Response<T> success(T t) {
        okhttp3.Response.Builder builderProtocol = new okhttp3.Response.Builder().code(DisplayText.DISPLAY_TEXT_MAXIMUM_SIZE).message("OK").protocol(Protocol.HTTP_1_1);
        Request.Builder builderUrl = new Request.Builder().url("http://localhost/");
        return success(t, builderProtocol.request(builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl)).build());
    }

    public T body() {
        return this.body;
    }

    public int code() {
        return this.rawResponse.code();
    }

    public ResponseBody errorBody() {
        return this.errorBody;
    }

    public Headers headers() {
        return this.rawResponse.headers();
    }

    public boolean isSuccessful() {
        return this.rawResponse.isSuccessful();
    }

    public String message() {
        return this.rawResponse.message();
    }

    public okhttp3.Response raw() {
        return this.rawResponse;
    }

    public String toString() {
        return this.rawResponse.toString();
    }

    public static <T> Response<T> success(int i, T t) {
        if (i >= 200 && i < 300) {
            okhttp3.Response.Builder builderProtocol = new okhttp3.Response.Builder().code(i).message("Response.success()").protocol(Protocol.HTTP_1_1);
            Request.Builder builderUrl = new Request.Builder().url("http://localhost/");
            return success(t, builderProtocol.request(builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl)).build());
        }
        throw new IllegalArgumentException("code < 200 or >= 300: " + i);
    }

    public static <T> Response<T> error(ResponseBody responseBody, okhttp3.Response response) {
        Objects.requireNonNull(responseBody, "body == null");
        Objects.requireNonNull(response, "rawResponse == null");
        if (!response.isSuccessful()) {
            return new Response<>(response, null, responseBody);
        }
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }

    public static <T> Response<T> success(T t, Headers headers) {
        Objects.requireNonNull(headers, "headers == null");
        okhttp3.Response.Builder builderHeaders = new okhttp3.Response.Builder().code(DisplayText.DISPLAY_TEXT_MAXIMUM_SIZE).message("OK").protocol(Protocol.HTTP_1_1).headers(headers);
        Request.Builder builderUrl = new Request.Builder().url("http://localhost/");
        return success(t, builderHeaders.request(builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl)).build());
    }

    public static <T> Response<T> success(T t, okhttp3.Response response) {
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.isSuccessful()) {
            return new Response<>(response, t, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }
}
