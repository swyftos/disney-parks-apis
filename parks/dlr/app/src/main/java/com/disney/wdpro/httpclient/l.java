package com.disney.wdpro.httpclient;

import com.google.common.collect.n1;
import com.google.common.collect.q1;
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

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class l {
    private static final String EMPTY_STRING = "";
    private static c logLevel;
    private my.a akamaiManager;
    private h defaultDecoder;
    private p httpClientAdapter;
    private b interceptorFactory;

    class a implements my.a {
        a() {
        }

        @Override // my.a
        public String a() {
            return "";
        }

        @Override // my.a
        public String b() {
            return "";
        }

        @Override // my.a
        public void initialize() {
        }
    }

    public interface b {
        List<w> a();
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
        private d0.a method;
        protected Class<T> payloadClass;
        private Integer readTimeout;
        private Object requestBody;
        private k0.c uriBuilder;
        private List<e0> requestInterceptors = n1.i();
        private List<g0> responseInterceptors = n1.i();
        private Class<?> errorPayloadClass = i0.class;
        protected j encoder = new j.a();
        private Map<String, String> httpHeaders = q1.t();

        public d(String str, d0.a aVar, Class<T> cls) {
            this.payloadClass = cls;
            this.method = aVar;
            this.uriBuilder = k0.s(str).a();
            this.decoder = l.this.defaultDecoder;
            List<w> listA = l.this.interceptorFactory.a();
            if (listA != null) {
                this.requestInterceptors.addAll(listA);
                this.responseInterceptors.addAll(listA);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ f0 k() {
            try {
                return l.this.httpClientAdapter.a(h(), this.decoder, this.encoder, this.requestInterceptors, this.responseInterceptors);
            } catch (IOException e) {
                throw new CompletionException(e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ f0 l(f0 f0Var, Throwable th) {
            return th != null ? new f0(null, 500, null) : f0Var;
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

        protected d0<T> h() {
            try {
                return new d0<>(new URL(this.uriBuilder.g().toString()), this.method, this.httpHeaders, this.payloadClass, this.errorPayloadClass, this.requestBody, this.connectTimeout, this.readTimeout);
            } catch (MalformedURLException e) {
                throw new IllegalArgumentException("Creating the url", e);
            }
        }

        public f0<T> i() throws IOException {
            com.google.common.base.s.z(!this.executed, "The request is already executed.");
            this.executed = true;
            return l.this.httpClientAdapter.a(h(), this.decoder, this.encoder, this.requestInterceptors, this.responseInterceptors);
        }

        public Future<f0<T>> j() {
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
                    return this.a.l((f0) obj, (Throwable) obj2);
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
            t(my.a.AKAMAI_TRAFFIC_PROTECTION_HEADER_KEY, strB);
            t("User-Agent", strA);
            return this;
        }

        public d<T> p(Object obj) {
            com.google.common.base.s.t(obj, "The requestBody cannot be null.");
            com.google.common.base.s.z(this.method != d0.a.GET, "The requestBody is not allowed in a 'Get' method");
            this.requestBody = obj;
            return this;
        }

        public d<T> q(int i) {
            this.connectTimeout = Integer.valueOf(i);
            return this;
        }

        public d<T> r(Class<? extends h0> cls) {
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

        public d<T> x(e0 e0Var) {
            com.google.common.base.s.t(e0Var, "The request interceptor cannot be null.");
            this.requestInterceptors.add(e0Var);
            return this;
        }

        public d<T> y(h hVar) {
            com.google.common.base.s.t(hVar, "The decoder cannot be null.");
            this.decoder = hVar;
            return this;
        }

        public d<T> z(g0 g0Var) {
            com.google.common.base.s.t(g0Var, "The response interceptor cannot be null.");
            this.responseInterceptors.add(g0Var);
            return this;
        }
    }

    public <T> l() {
        this(new u());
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

    protected <T> d<T> e(String str, d0.a aVar, Class<T> cls) {
        com.google.common.base.s.t(str, "The url cannot be null.");
        com.google.common.base.s.t(cls, "The payload class cannot be null.");
        return new d<>(str, aVar, cls);
    }

    public <T> d<T> f(String str, Class<T> cls) {
        return e(str, d0.a.DELETE, cls);
    }

    public <T> d<T> g(String str, Class<T> cls) {
        return e(str, d0.a.GET, cls);
    }

    public <T> d<T> i(String str, Class<T> cls) {
        return e(str, d0.a.POST, cls);
    }

    public <T> d<T> j(String str, Class<T> cls) {
        return e(str, d0.a.PUT, cls);
    }

    public <T> l(p pVar) {
        this(pVar, new h.a());
    }

    public <T> l(p pVar, h hVar) {
        this(pVar, new b() { // from class: com.disney.wdpro.httpclient.k
            @Override // com.disney.wdpro.httpclient.l.b
            public final List a() {
                return n1.i();
            }
        }, hVar);
    }

    public <T> l(p pVar, b bVar, h hVar) {
        this(pVar, bVar, hVar, new a());
    }

    @Inject
    public <T> l(p pVar, b bVar, h hVar, my.a aVar) {
        com.google.common.base.s.t(pVar, "The adapter cannot be null.");
        com.google.common.base.s.t(bVar, "The interceptor factory cannot be null.");
        this.httpClientAdapter = pVar;
        this.interceptorFactory = bVar;
        this.defaultDecoder = hVar;
        this.akamaiManager = aVar;
    }
}
