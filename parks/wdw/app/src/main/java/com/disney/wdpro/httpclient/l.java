package com.disney.wdpro.httpclient;

import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.Future;
import java.util.function.BiFunction;
import java.util.function.Supplier;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class l {
    private static final String EMPTY_STRING = "";
    private static c logLevel;
    private az.a akamaiManager;
    private h defaultDecoder;
    private o httpClientAdapter;
    private b interceptorFactory;

    class a implements az.a {
        a() {
        }

        @Override // az.a
        public String a() {
            return "";
        }

        @Override // az.a
        public String b() {
            return "";
        }

        @Override // az.a
        public void initialize() {
        }
    }

    public interface b {
        List<v> a();
    }

    public enum c {
        NONE,
        BASIC,
        HEADERS,
        FULL
    }

    public class d<T> {
        private Integer connectTimeout;
        protected h decoder;
        private boolean executed;
        private c0.a method;
        protected Class<T> payloadClass;
        private Integer readTimeout;
        private Object requestBody;
        private j0.c uriBuilder;
        private List<d0> requestInterceptors = q1.i();
        private List<f0> responseInterceptors = q1.i();
        private Class<?> errorPayloadClass = h0.class;
        protected j encoder = new j.a();
        private Map<String, String> httpHeaders = t1.t();

        public d(String str, c0.a aVar, Class<T> cls) {
            this.payloadClass = cls;
            this.method = aVar;
            this.uriBuilder = j0.s(str).a();
            this.decoder = l.this.defaultDecoder;
            List<v> listA = l.this.interceptorFactory.a();
            if (listA != null) {
                this.requestInterceptors.addAll(listA);
                this.responseInterceptors.addAll(listA);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ e0 k() {
            try {
                return l.this.httpClientAdapter.a(h(), this.decoder, this.encoder, this.requestInterceptors, this.responseInterceptors);
            } catch (IOException e) {
                throw new CompletionException(e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ e0 l(e0 e0Var, Throwable th) {
            return th != null ? new e0(null, 500, null) : e0Var;
        }

        public d<T> c() {
            this.httpHeaders.put("Accept", "*/*");
            return this;
        }

        public d<T> d() {
            this.httpHeaders.put("Accept", "application/json");
            return this;
        }

        public d<T> e() {
            this.httpHeaders.put("Content-Type", "*/*");
            return this;
        }

        public d<T> f(String str) {
            com.google.common.base.s.t(str, "The new segment cannot be null.");
            this.uriBuilder.a(str);
            return this;
        }

        public d<T> g(String str) {
            com.google.common.base.s.t(str, "The new segment cannot be null.");
            this.uriBuilder.b(str);
            return this;
        }

        protected c0<T> h() {
            try {
                return new c0<>(new URL(this.uriBuilder.g().toString()), this.method, this.httpHeaders, this.payloadClass, this.errorPayloadClass, this.requestBody, this.connectTimeout, this.readTimeout);
            } catch (MalformedURLException e) {
                throw new IllegalArgumentException("Creating the url", e);
            }
        }

        public e0<T> i() throws IOException {
            com.google.common.base.s.z(!this.executed, "The request is already executed.");
            this.executed = true;
            return l.this.httpClientAdapter.a(h(), this.decoder, this.encoder, this.requestInterceptors, this.responseInterceptors);
        }

        public Future<e0<T>> j() {
            com.google.common.base.s.z(!this.executed, "The request is already executed.");
            this.executed = true;
            return CompletableFuture.supplyAsync(new Supplier() { // from class: com.disney.wdpro.httpclient.m
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.a.k();
                }
            }).handle(new BiFunction() { // from class: com.disney.wdpro.httpclient.n
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return this.a.l((e0) obj, (Throwable) obj2);
                }
            });
        }

        public d<T> m() {
            this.httpHeaders.put("Content-Type", "application/json");
            return this;
        }

        public d<T> n() {
            this.httpHeaders.put("Content-Type", "application/x-www-form-urlencoded");
            return this;
        }

        public d<T> o() {
            String strB = l.this.akamaiManager.b();
            String strA = l.this.akamaiManager.a();
            t(az.a.AKAMAI_TRAFFIC_PROTECTION_HEADER_KEY, strB);
            t("User-Agent", strA);
            return this;
        }

        public d<T> p(Object obj) {
            com.google.common.base.s.t(obj, "The requestBody cannot be null.");
            com.google.common.base.s.z(this.method != c0.a.GET, "The requestBody is not allowed in a 'Get' method");
            this.requestBody = obj;
            return this;
        }

        public d<T> q(int i) {
            this.connectTimeout = Integer.valueOf(i);
            return this;
        }

        public d<T> r(Class<? extends g0> cls) {
            com.google.common.base.s.t(cls, "The response interceptor cannot be null.");
            this.errorPayloadClass = cls;
            return this;
        }

        public d<T> s() {
            com.google.common.base.s.t(this.errorPayloadClass, "The response interceptor cannot be null.");
            this.errorPayloadClass = JsonObject.class;
            return this;
        }

        public d<T> t(String str, String str2) {
            com.google.common.base.s.t(str, "The header key cannot be null.");
            com.google.common.base.s.t(str, "The header value cannot be null.");
            this.httpHeaders.put(str, str2);
            return this;
        }

        public d<T> u(String str, String str2) {
            com.google.common.base.s.t(str, "The param key cannot be null.");
            com.google.common.base.s.t(str2, "The param value cannot be null.");
            this.uriBuilder.c(str, str2);
            return this;
        }

        public d<T> v(int i) {
            this.readTimeout = Integer.valueOf(i);
            return this;
        }

        public d<T> w(j jVar) {
            com.google.common.base.s.t(jVar, "The encoder cannot be null.");
            this.encoder = jVar;
            return this;
        }

        public d<T> x(d0 d0Var) {
            com.google.common.base.s.t(d0Var, "The request interceptor cannot be null.");
            this.requestInterceptors.add(d0Var);
            return this;
        }

        public d<T> y(h hVar) {
            com.google.common.base.s.t(hVar, "The decoder cannot be null.");
            this.decoder = hVar;
            return this;
        }

        public d<T> z(f0 f0Var) {
            com.google.common.base.s.t(f0Var, "The response interceptor cannot be null.");
            this.responseInterceptors.add(f0Var);
            return this;
        }
    }

    public <T> l() {
        this(new t());
    }

    public static c h() {
        if (logLevel == null) {
            logLevel = c.NONE;
        }
        return logLevel;
    }

    public static void k(c cVar) {
        com.google.common.base.s.t(cVar, "logLevel cannot be null");
        if (logLevel == null) {
            logLevel = cVar;
        }
    }

    protected <T> d<T> e(String str, c0.a aVar, Class<T> cls) {
        com.google.common.base.s.t(str, "The url cannot be null.");
        com.google.common.base.s.t(cls, "The payload class cannot be null.");
        return new d<>(str, aVar, cls);
    }

    public <T> d<T> f(String str, Class<T> cls) {
        return e(str, c0.a.DELETE, cls);
    }

    public <T> d<T> g(String str, Class<T> cls) {
        return e(str, c0.a.GET, cls);
    }

    public <T> d<T> i(String str, Class<T> cls) {
        return e(str, c0.a.POST, cls);
    }

    public <T> d<T> j(String str, Class<T> cls) {
        return e(str, c0.a.PUT, cls);
    }

    public <T> l(o oVar) {
        this(oVar, new h.a());
    }

    public <T> l(o oVar, h hVar) {
        this(oVar, new b() { // from class: com.disney.wdpro.httpclient.k
            @Override // com.disney.wdpro.httpclient.l.b
            public final List a() {
                return q1.i();
            }
        }, hVar);
    }

    public <T> l(o oVar, b bVar, h hVar) {
        this(oVar, bVar, hVar, new a());
    }

    @Inject
    public <T> l(o oVar, b bVar, h hVar, az.a aVar) {
        com.google.common.base.s.t(oVar, "The adapter cannot be null.");
        com.google.common.base.s.t(bVar, "The interceptor factory cannot be null.");
        this.httpClientAdapter = oVar;
        this.interceptorFactory = bVar;
        this.defaultDecoder = hVar;
        this.akamaiManager = aVar;
    }
}
