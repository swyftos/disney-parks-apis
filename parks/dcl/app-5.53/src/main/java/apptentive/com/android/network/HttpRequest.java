package apptentive.com.android.network;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u00013BQ\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b*\u0010+R\"\u0010-\u001a\u00020,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00064"}, d2 = {"Lapptentive/com/android/network/HttpRequest;", "T", "", "Lapptentive/com/android/network/HttpMethod;", "method", "Ljava/net/URL;", "url", "Lapptentive/com/android/network/HttpHeaders;", AnalyticsConstants.EventDataKeys.Analytics.HEADERS_RESPONSE, "Lapptentive/com/android/network/HttpRequestBody;", "requestBody", "Lapptentive/com/android/network/HttpResponseReader;", "responseReader", "", "tag", "userData", "<init>", "(Lapptentive/com/android/network/HttpMethod;Ljava/net/URL;Lapptentive/com/android/network/HttpHeaders;Lapptentive/com/android/network/HttpRequestBody;Lapptentive/com/android/network/HttpResponseReader;Ljava/lang/String;Ljava/lang/Object;)V", "Lapptentive/com/android/network/HttpNetworkResponse;", "response", "readResponseObject$apptentive_core_release", "(Lapptentive/com/android/network/HttpNetworkResponse;)Ljava/lang/Object;", "readResponseObject", "Lapptentive/com/android/network/HttpMethod;", "getMethod", "()Lapptentive/com/android/network/HttpMethod;", "Ljava/net/URL;", "getUrl", "()Ljava/net/URL;", "Lapptentive/com/android/network/HttpHeaders;", "getHeaders", "()Lapptentive/com/android/network/HttpHeaders;", "Lapptentive/com/android/network/HttpRequestBody;", "getRequestBody", "()Lapptentive/com/android/network/HttpRequestBody;", "Lapptentive/com/android/network/HttpResponseReader;", "getResponseReader", "()Lapptentive/com/android/network/HttpResponseReader;", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "Ljava/lang/Object;", "getUserData", "()Ljava/lang/Object;", "", "numRetries", "I", "getNumRetries$apptentive_core_release", "()I", "setNumRetries$apptentive_core_release", "(I)V", "Builder", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HttpRequest<T> {
    private final HttpHeaders headers;
    private final HttpMethod method;
    private int numRetries;
    private final HttpRequestBody requestBody;
    private final HttpResponseReader<T> responseReader;
    private final String tag;
    private final URL url;
    private final Object userData;

    public /* synthetic */ HttpRequest(HttpMethod httpMethod, URL url, HttpHeaders httpHeaders, HttpRequestBody httpRequestBody, HttpResponseReader httpResponseReader, String str, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(httpMethod, url, httpHeaders, httpRequestBody, httpResponseReader, str, obj);
    }

    private HttpRequest(HttpMethod httpMethod, URL url, HttpHeaders httpHeaders, HttpRequestBody httpRequestBody, HttpResponseReader<T> httpResponseReader, String str, Object obj) {
        this.method = httpMethod;
        this.url = url;
        this.headers = httpHeaders;
        this.requestBody = httpRequestBody;
        this.responseReader = httpResponseReader;
        this.tag = str;
        this.userData = obj;
    }

    public final HttpMethod getMethod() {
        return this.method;
    }

    public final URL getUrl() {
        return this.url;
    }

    public final HttpHeaders getHeaders() {
        return this.headers;
    }

    public final HttpRequestBody getRequestBody() {
        return this.requestBody;
    }

    /* JADX INFO: renamed from: getNumRetries$apptentive_core_release, reason: from getter */
    public final int getNumRetries() {
        return this.numRetries;
    }

    public final void setNumRetries$apptentive_core_release(int i) {
        this.numRetries = i;
    }

    public final T readResponseObject$apptentive_core_release(HttpNetworkResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return this.responseReader.read(response);
    }

    /* JADX INFO: compiled from: HttpRequest.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\bJ+\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000eJ'\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000fJ'\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\n\u0010\u0012J#\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010\u0018\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010-R\u001c\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00010\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u00100R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00101R\u0018\u00102\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00104\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00066"}, d2 = {"Lapptentive/com/android/network/HttpRequest$Builder;", "T", "", "Ljava/net/URL;", "url", "<init>", "(Ljava/net/URL;)V", "", "(Ljava/lang/String;)V", "Lapptentive/com/android/network/HttpMethod;", "method", "", "body", "contentType", "(Lapptentive/com/android/network/HttpMethod;[BLjava/lang/String;)Lapptentive/com/android/network/HttpRequest$Builder;", "(Lapptentive/com/android/network/HttpMethod;Ljava/lang/Object;)Lapptentive/com/android/network/HttpRequest$Builder;", "Lapptentive/com/android/network/HttpRequestBody;", "requestBody", "(Lapptentive/com/android/network/HttpMethod;Lapptentive/com/android/network/HttpRequestBody;)Lapptentive/com/android/network/HttpRequest$Builder;", "name", "value", "header", "(Ljava/lang/String;Ljava/lang/String;)Lapptentive/com/android/network/HttpRequest$Builder;", "Lapptentive/com/android/network/HttpHeaders;", AnalyticsConstants.EventDataKeys.Analytics.HEADERS_RESPONSE, "(Lapptentive/com/android/network/HttpHeaders;)Lapptentive/com/android/network/HttpRequest$Builder;", "Lapptentive/com/android/network/HttpResponseReader;", "responseReader", "(Lapptentive/com/android/network/HttpResponseReader;)Lapptentive/com/android/network/HttpRequest$Builder;", "Lapptentive/com/android/network/HttpRequest;", "build", "()Lapptentive/com/android/network/HttpRequest;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/net/URL;", "getUrl", "()Ljava/net/URL;", "Lapptentive/com/android/network/MutableHttpHeaders;", "Lapptentive/com/android/network/MutableHttpHeaders;", "reader", "Lapptentive/com/android/network/HttpResponseReader;", "Lapptentive/com/android/network/HttpMethod;", "Lapptentive/com/android/network/HttpRequestBody;", "tag", "Ljava/lang/String;", "userData", "Ljava/lang/Object;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Builder<T> {
        private final MutableHttpHeaders headers;
        private HttpMethod method;
        private HttpResponseReader<T> reader;
        private HttpRequestBody requestBody;
        private String tag;
        private final URL url;
        private Object userData;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Builder) && Intrinsics.areEqual(this.url, ((Builder) other).url);
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        public String toString() {
            return "Builder(url=" + this.url + ')';
        }

        public Builder(URL url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.headers = new MutableHttpHeaders();
            this.method = HttpMethod.GET;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(String str) {
            this(new URL(str));
            Intrinsics.checkNotNullParameter(str, "url");
        }

        public final Builder<T> method(HttpMethod method, byte[] body, String contentType) {
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return method(method, (HttpRequestBody) new BinaryRequestBody(body, contentType));
        }

        public final Builder<T> method(HttpMethod method, Object body) {
            Intrinsics.checkNotNullParameter(method, "method");
            return method(method, (HttpRequestBody) (body != null ? new HttpJsonRequestBody(body) : null));
        }

        public final Builder<T> method(HttpMethod method, HttpRequestBody requestBody) {
            Intrinsics.checkNotNullParameter(method, "method");
            if (requestBody != null && method != HttpMethod.POST && method != HttpMethod.PUT && method != HttpMethod.PATCH && method != HttpMethod.DELETE) {
                throw new IllegalArgumentException("Request requestBody cannot be used with " + method + " method");
            }
            this.method = method;
            this.requestBody = requestBody;
            return this;
        }

        public final Builder<T> header(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.headers.set(name, value);
            return this;
        }

        public final Builder<T> headers(HttpHeaders headers) {
            Intrinsics.checkNotNullParameter(headers, AnalyticsConstants.EventDataKeys.Analytics.HEADERS_RESPONSE);
            this.headers.clear();
            this.headers.addAll(headers);
            return this;
        }

        public final Builder<T> responseReader(HttpResponseReader<T> responseReader) {
            Intrinsics.checkNotNullParameter(responseReader, "responseReader");
            this.reader = responseReader;
            return this;
        }

        public final HttpRequest<T> build() {
            HttpResponseReader<T> httpResponseReader = this.reader;
            if (httpResponseReader == null) {
                throw new IllegalStateException("Builder is missing a response reader");
            }
            HttpMethod httpMethod = this.method;
            URL url = this.url;
            if (httpResponseReader == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reader");
                httpResponseReader = null;
            }
            HttpRequestBody httpRequestBody = this.requestBody;
            return new HttpRequest<>(httpMethod, url, this.headers, httpRequestBody, httpResponseReader, this.tag, this.userData, null);
        }
    }
}
