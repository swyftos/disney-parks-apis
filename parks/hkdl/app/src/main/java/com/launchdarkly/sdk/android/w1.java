package com.launchdarkly.sdk.android;

import android.os.Process;
import com.google.gson.Gson;
import com.launchdarkly.sdk.LDContext;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.net.URI;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Instrumented
final class w1 implements jf0.e {
    private ef0.b a;
    private final LDContext b;
    private final nf0.d c;
    private final boolean d;
    final int e;
    private final boolean f;
    private final URI g;
    private final jf0.f h;
    private final m0 i;
    private final boolean j;
    private volatile boolean k = false;
    private boolean l = false;
    private final mf0.i m;
    private long n;
    private final ff0.c o;

    class a implements ef0.a {
        final /* synthetic */ jf0.b a;

        a(jf0.b bVar) {
            this.a = bVar;
        }

        @Override // ef0.a
        public void a(String str) {
        }

        @Override // ef0.a
        public void b(String str, df0.k kVar) {
            String strB = kVar.b();
            w1.this.o.c("onMessage: {}: {}", str, strB);
            w1.this.t(str, strB, this.a);
        }

        @Override // ef0.a
        public void c() {
            w1.this.o.i("Started LaunchDarkly EventStream");
            if (w1.this.m != null) {
                w1.this.m.g(w1.this.n, (int) (System.currentTimeMillis() - w1.this.n), false);
            }
        }

        @Override // ef0.a
        public void d() {
            w1.this.o.i("Closed LaunchDarkly EventStream");
        }

        @Override // ef0.a
        public void onError(Throwable th) {
            ff0.c cVar = w1.this.o;
            w1 w1Var = w1.this;
            i1.c(cVar, th, "Encountered EventStream error connecting to URI: {}", w1Var.s(w1Var.b));
            if (!(th instanceof df0.x)) {
                this.a.onError(new LDFailure("Network error in stream connection", th, LDFailure.a.NETWORK_FAILURE));
                return;
            }
            if (w1.this.m != null) {
                w1.this.m.g(w1.this.n, (int) (System.currentTimeMillis() - w1.this.n), true);
            }
            int iA = ((df0.x) th).a();
            if (iA < 400 || iA >= 500) {
                w1.this.n = System.currentTimeMillis();
                this.a.onError(new LDInvalidResponseCodeFailure("Unexpected Response Code From Stream Connection", th, iA, true));
                return;
            }
            w1.this.o.f("Encountered non-retriable error: {}. Aborting connection to stream. Verify correct Mobile Key and Stream URI", Integer.valueOf(iA));
            w1.this.k = false;
            this.a.onError(new LDInvalidResponseCodeFailure("Unexpected Response Code From Stream Connection", th, iA, false));
            if (iA == 401) {
                w1.this.l = true;
                w1.this.h.b();
            }
            w1.this.c(null);
        }
    }

    private static final class b {
        private final String a;
        private final int b;
    }

    w1(jf0.c cVar, LDContext lDContext, jf0.f fVar, m0 m0Var, int i, boolean z) {
        this.b = lDContext;
        this.h = fVar;
        this.i = m0Var;
        this.g = cVar.i().c();
        this.c = i1.e(cVar);
        this.d = cVar.j();
        this.f = cVar.g().d();
        this.e = i;
        this.j = z;
        this.m = s.o(cVar).p();
        this.o = cVar.a();
    }

    public static /* synthetic */ void d(w1 w1Var, jf0.b bVar) {
        w1Var.getClass();
        Process.setThreadPriority(10);
        w1Var.u();
        if (bVar != null) {
            bVar.onSuccess(null);
        }
    }

    public static /* synthetic */ Request e(w1 w1Var, Request request) {
        w1Var.getClass();
        Request.Builder builderHeaders = request.newBuilder().headers(request.headers().newBuilder().addAll(w1Var.c.f().build()).build());
        return builderHeaders == null ? builderHeaders.build() : OkHttp3Instrumentation.build(builderHeaders);
    }

    public static /* synthetic */ void f(w1 w1Var, OkHttpClient.Builder builder) {
        w1Var.c.a(builder);
        builder.readTimeout(300000L, TimeUnit.MILLISECONDS);
    }

    private void p(String str, jf0.b<Boolean> bVar) {
        try {
            Gson gsonA = lf0.a.a();
            b bVar2 = (b) (gsonA == null ? gsonA.fromJson(str, b.class) : GsonInstrumentation.fromJson(gsonA, str, b.class));
            if (bVar2 == null) {
                return;
            }
            this.h.a(this.b, DataModel$Flag.a(bVar2.a, bVar2.b));
            bVar.onSuccess(null);
        } catch (Exception unused) {
            this.o.b("Invalid DELETE payload: {}", str);
            bVar.onError(new LDFailure("Invalid DELETE payload", LDFailure.a.INVALID_RESPONSE_BODY));
        }
    }

    private void q(String str, jf0.b<Boolean> bVar) {
        try {
            DataModel$Flag dataModel$FlagB = DataModel$Flag.b(str);
            if (dataModel$FlagB == null) {
                return;
            }
            this.h.a(this.b, dataModel$FlagB);
            bVar.onSuccess(null);
        } catch (com.launchdarkly.sdk.json.g unused) {
            this.o.b("Invalid PATCH payload: {}", str);
            bVar.onError(new LDFailure("Invalid PATCH payload", LDFailure.a.INVALID_RESPONSE_BODY));
        }
    }

    private RequestBody r(LDContext lDContext) {
        this.o.a("Attempting to report user in stream");
        return RequestBody.create(com.launchdarkly.sdk.json.d.b(lDContext), c1.t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public URI s(LDContext lDContext) {
        URI uriA = nf0.c.a(this.g, "/meval");
        if (!this.f && lDContext != null) {
            uriA = nf0.c.a(uriA, i1.h(lDContext));
        }
        if (!this.d) {
            return uriA;
        }
        return URI.create(uriA.toString() + "?withReasons=true");
    }

    private synchronized void u() {
        try {
            ef0.b bVar = this.a;
            if (bVar != null) {
                bVar.close();
            }
            this.k = false;
            this.a = null;
            this.o.a("Stopped.");
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // jf0.e
    public boolean a(boolean z, LDContext lDContext) {
        if (lDContext.equals(this.b)) {
            return z && !this.j;
        }
        return true;
    }

    @Override // jf0.e
    public void b(jf0.b<Boolean> bVar) {
        if (this.k || this.l) {
            return;
        }
        this.o.a("Starting.");
        a aVar = new a(bVar);
        df0.j jVarN = df0.c.b(s(this.b)).j(new df0.j.e() { // from class: com.launchdarkly.sdk.android.t1
            @Override // df0.j.e
            public final void a(OkHttpClient.Builder builder) {
                w1.f(this.a, builder);
            }
        }).n(new df0.j.g() { // from class: com.launchdarkly.sdk.android.u1
            @Override // df0.j.g
            public final Request a(Request request) {
                return w1.e(this.a, request);
            }
        });
        if (this.f) {
            jVarN = jVarN.m("REPORT", r(this.b));
        }
        df0.g.a aVar2 = new df0.g.a(jVarN);
        long j = this.e;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        df0.g.a aVarM = aVar2.l(j, timeUnit).m(df0.p.b().c(300000L, timeUnit));
        this.n = System.currentTimeMillis();
        ef0.b bVarI = new ef0.b.d(aVar, aVarM).i();
        this.a = bVarI;
        bVarI.s();
        this.k = true;
    }

    @Override // jf0.e
    public void c(final jf0.b<Void> bVar) {
        this.o.a("Stopping.");
        new Thread(new Runnable() { // from class: com.launchdarkly.sdk.android.v1
            @Override // java.lang.Runnable
            public final void run() {
                w1.d(this.a, bVar);
            }
        }).start();
    }

    void t(String str, String str2, jf0.b<Boolean> bVar) {
        String lowerCase = str.toLowerCase();
        lowerCase.getClass();
        switch (lowerCase) {
            case "delete":
                p(str2, bVar);
                break;
            case "put":
                try {
                    this.h.d(this.b, EnvironmentData.a(str2).b());
                    bVar.onSuccess(Boolean.TRUE);
                    break;
                } catch (Exception e) {
                    this.o.b("Received invalid JSON flag data: {}", str2);
                    bVar.onError(new LDFailure("Invalid JSON received from flags endpoint", e, LDFailure.a.INVALID_RESPONSE_BODY));
                    return;
                }
                break;
            case "ping":
                f0.h(this.i, this.b, this.h, bVar, this.o);
                break;
            case "patch":
                q(str2, bVar);
                break;
            default:
                this.o.b("Found an unknown stream protocol: {}", str);
                bVar.onError(new LDFailure("Unknown Stream Element Type", null, LDFailure.a.UNEXPECTED_STREAM_ELEMENT_TYPE));
                break;
        }
    }
}
