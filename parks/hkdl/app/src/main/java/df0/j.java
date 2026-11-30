package df0;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.Closeable;
import java.io.IOException;
import java.net.URI;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Call;
import okhttp3.ConnectionPool;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class j extends df0.c {
    private static final Headers e = new Headers.Builder().add("Accept", "text/event-stream").add("Cache-Control", "no-cache").build();
    final URI a;
    private final e b;
    private final OkHttpClient c;
    private final g d;

    class a implements e {
        final /* synthetic */ e a;

        a(e eVar) {
            this.a = eVar;
        }

        @Override // df0.j.e
        public void a(OkHttpClient.Builder builder) {
            j.this.b.a(builder);
            this.a.a(builder);
        }
    }

    class b implements g {
        final /* synthetic */ g a;

        b(g gVar) {
            this.a = gVar;
        }

        @Override // df0.j.g
        public Request a(Request request) {
            return this.a.a(j.this.d.a(request));
        }
    }

    @Instrumented
    class c implements g {
        final /* synthetic */ String a;
        final /* synthetic */ RequestBody b;

        c(String str, RequestBody requestBody) {
            this.a = str;
            this.b = requestBody;
        }

        @Override // df0.j.g
        public Request a(Request request) {
            Request.Builder builderMethod = request.newBuilder().method(this.a, this.b);
            return builderMethod == null ? builderMethod.build() : OkHttp3Instrumentation.build(builderMethod);
        }
    }

    @Instrumented
    class d extends df0.c.a {
        final OkHttpClient a = f();
        private final ff0.c b;

        d(ff0.c cVar) {
            this.b = cVar;
        }

        private OkHttpClient f() {
            if (j.this.c != null) {
                return j.this.c;
            }
            OkHttpClient.Builder builderConnectionPool = new OkHttpClient.Builder().connectionPool(new ConnectionPool(1, 1L, TimeUnit.SECONDS));
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            OkHttpClient.Builder builderRetryOnConnectionFailure = builderConnectionPool.connectTimeout(10000L, timeUnit).readTimeout(5000L, timeUnit).writeTimeout(5000L, timeUnit).retryOnConnectionFailure(false);
            try {
                builderRetryOnConnectionFailure.sslSocketFactory(new l(), j.l());
            } catch (GeneralSecurityException unused) {
            }
            if (j.this.b != null) {
                j.this.b.a(builderRetryOnConnectionFailure);
            }
            return builderRetryOnConnectionFailure.build();
        }

        private Request i(String str) {
            Request.Builder builderHeaders = new Request.Builder().url(HttpUrl.get(j.this.a)).headers(j.e);
            if (str != null && !str.isEmpty()) {
                builderHeaders.addHeader("Last-Event-ID", str);
            }
            if (j.this.d == null) {
                return builderHeaders == null ? builderHeaders.build() : OkHttp3Instrumentation.build(builderHeaders);
            }
            return j.this.d.a(builderHeaders == null ? builderHeaders.build() : OkHttp3Instrumentation.build(builderHeaders));
        }

        @Override // df0.c.a
        public df0.c.a.C0060a a(String str) throws w {
            this.b.b("Attempting to connect to SSE stream at {}", j.this.a);
            Request requestI = i(str);
            OkHttpClient okHttpClient = this.a;
            Call callNewCall = okHttpClient == null ? okHttpClient.newCall(requestI) : OkHttp3Instrumentation.newCall(okHttpClient, requestI);
            try {
                Response responseExecute = callNewCall.execute();
                if (responseExecute.isSuccessful()) {
                    return new df0.c.a.C0060a(responseExecute.body().byteStream(), j.this.a, new f(callNewCall), o.a(responseExecute.headers()));
                }
                n nVarA = o.a(responseExecute.headers());
                responseExecute.close();
                this.b.j("Server returned HTTP error {}", Integer.valueOf(responseExecute.code()));
                throw new x(responseExecute.code(), nVarA);
            } catch (IOException e) {
                this.b.j("Connection failed: {}", ff0.e.b(e));
                throw new y(e);
            }
        }

        @Override // df0.c.a
        public URI b() {
            return j.this.a;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (j.this.c == null) {
                if (this.a.connectionPool() != null) {
                    this.a.connectionPool().evictAll();
                }
                if (this.a.dispatcher() != null) {
                    this.a.dispatcher().cancelAll();
                    if (this.a.dispatcher().executorService() != null) {
                        this.a.dispatcher().executorService().shutdownNow();
                    }
                }
            }
        }
    }

    public interface e {
        void a(OkHttpClient.Builder builder);
    }

    private static class f implements Closeable {
        private final Call a;

        f(Call call) {
            this.a = call;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.a.cancel();
        }
    }

    public interface g {
        Request a(Request request);
    }

    j(URI uri) {
        this(uri, null, null, null);
    }

    private j h(e eVar) {
        if (eVar == null) {
            return this;
        }
        if (this.b != null) {
            eVar = new a(eVar);
        }
        return new j(this.a, eVar, this.c, this.d);
    }

    private j i(g gVar) {
        if (gVar == null) {
            return this;
        }
        if (this.d != null) {
            gVar = new b(gVar);
        }
        return new j(this.a, this.b, this.c, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static X509TrustManager l() throws GeneralSecurityException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                return (X509TrustManager) trustManager;
            }
        }
        throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
    }

    public j j(e eVar) {
        return h(eVar);
    }

    @Override // df0.c
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public d a(ff0.c cVar) {
        return new d(cVar);
    }

    public j m(String str, RequestBody requestBody) {
        return i(new c(str, requestBody));
    }

    public j n(g gVar) {
        return i(gVar);
    }

    private j(URI uri, e eVar, OkHttpClient okHttpClient, g gVar) {
        if (uri == null) {
            throw new IllegalArgumentException("URI must not be null");
        }
        if (!uri.getScheme().equals("http") && !uri.getScheme().equals("https")) {
            throw new IllegalArgumentException("URI scheme must be http or https");
        }
        this.a = uri;
        this.c = okHttpClient;
        this.b = eVar;
        this.d = gVar;
    }
}
