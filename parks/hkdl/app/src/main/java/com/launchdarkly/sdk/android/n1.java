package com.launchdarkly.sdk.android;

import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
final class n1 {
    private final jf0.k a;
    private final ff0.c b;
    private final Object c = new Object();
    private Map<com.launchdarkly.sdk.d, String> d = new HashMap();
    private final AtomicBoolean e = new AtomicBoolean(false);

    @Instrumented
    final class a {
        private final String a;

        a(String str) {
            this.a = "LaunchDarkly_" + i1.j(str);
        }

        public b a() {
            LDFailure lDFailure;
            Long lO = n1.this.o(this.a, "lastSuccessfulConnection");
            Long lO2 = n1.this.o(this.a, "lastFailedConnection");
            String strN = n1.this.n(this.a, "lastFailure");
            if (strN != null) {
                try {
                    Gson gsonA = lf0.a.a();
                    lDFailure = (LDFailure) (gsonA == null ? gsonA.fromJson(strN, LDFailure.class) : GsonInstrumentation.fromJson(gsonA, strN, LDFailure.class));
                } catch (Exception unused) {
                    lDFailure = null;
                }
            } else {
                lDFailure = null;
            }
            return new b(lO, lO2, lDFailure);
        }

        public EnvironmentData b(String str) {
            n1 n1Var = n1.this;
            String strN = n1Var.n(this.a, n1Var.j(str));
            if (strN == null) {
                return null;
            }
            try {
                return EnvironmentData.a(strN);
            } catch (com.launchdarkly.sdk.json.g unused) {
                return null;
            }
        }

        public j0 c() {
            String strN = n1.this.n(this.a, "index");
            try {
                return strN == null ? new j0() : j0.a(strN);
            } catch (com.launchdarkly.sdk.json.g unused) {
                return null;
            }
        }

        public Long d(String str, String str2) {
            n1 n1Var = n1.this;
            if (!Objects.equals(n1Var.n(this.a, n1Var.i(str)), str2)) {
                return null;
            }
            for (j0.b bVar : c().a) {
                if (bVar.a.equals(str)) {
                    return Long.valueOf(bVar.b);
                }
            }
            return null;
        }

        public void e(String str) {
            n1 n1Var = n1.this;
            n1Var.p(this.a, n1Var.j(str), null);
            n1 n1Var2 = n1.this;
            n1Var2.p(this.a, n1Var2.i(str), null);
        }

        public void f(b bVar) {
            HashMap map = new HashMap();
            Long l = bVar.a;
            String json = null;
            map.put("lastSuccessfulConnection", l == null ? null : String.valueOf(l));
            Long l2 = bVar.b;
            map.put("lastFailedConnection", l2 == null ? null : String.valueOf(l2));
            if (bVar.c != null) {
                Gson gsonA = lf0.a.a();
                LDFailure lDFailure = bVar.c;
                json = gsonA == null ? gsonA.toJson(lDFailure) : GsonInstrumentation.toJson(gsonA, lDFailure);
            }
            map.put("lastFailure", json);
            n1.this.q(this.a, map);
        }

        public void g(String str, String str2, EnvironmentData environmentData) {
            n1 n1Var = n1.this;
            n1Var.p(this.a, n1Var.j(str), environmentData.d());
            n1 n1Var2 = n1.this;
            n1Var2.p(this.a, n1Var2.i(str), str2);
        }

        public void h(j0 j0Var) {
            n1.this.p(this.a, "index", j0Var.c());
        }
    }

    static class b {
        final Long a;
        final Long b;
        final LDFailure c;

        b(Long l, Long l2, LDFailure lDFailure) {
            this.a = l;
            this.b = l2;
            this.c = lDFailure;
        }
    }

    public n1(jf0.k kVar, ff0.c cVar) {
        this.a = kVar;
        this.b = cVar;
    }

    public static /* synthetic */ void a(n1 n1Var, com.launchdarkly.sdk.d dVar, String str) {
        n1Var.getClass();
        n1Var.p("LaunchDarkly", "anonKey_" + dVar.toString(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String i(String str) {
        return "contextFingerprint_" + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String j(String str) {
        return "flags_" + str;
    }

    private void k(Exception exc) {
        if (this.e.getAndSet(true)) {
            return;
        }
        i1.c(this.b, exc, "Failure in persistent data store", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String n(String str, String str2) {
        String value;
        try {
            synchronized (this.c) {
                value = this.a.getValue(str, str2);
            }
            return value;
        } catch (Exception e) {
            k(e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Long o(String str, String str2) {
        String strN = n(str, str2);
        if (strN == null) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(strN));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(String str, String str2, String str3) {
        try {
            synchronized (this.c) {
                this.a.a(str, str2, str3);
            }
        } catch (Exception e) {
            k(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(String str, Map<String, String> map) {
        try {
            synchronized (this.c) {
                this.a.d(str, map);
            }
        } catch (Exception e) {
            k(e);
        }
    }

    public String h(final com.launchdarkly.sdk.d dVar) {
        synchronized (this.d) {
            try {
                String str = this.d.get(dVar);
                if (str != null) {
                    return str;
                }
                String strN = n("LaunchDarkly", "anonKey_" + dVar.toString());
                if (strN != null) {
                    this.d.put(dVar, strN);
                    return strN;
                }
                final String string = UUID.randomUUID().toString();
                this.d.put(dVar, string);
                this.b.k("Did not find a generated key for context kind \"{}\". Generating a new one: {}", dVar, string);
                new Thread(new Runnable() { // from class: com.launchdarkly.sdk.android.m1
                    @Override // java.lang.Runnable
                    public final void run() {
                        n1.a(this.a, dVar, string);
                    }
                }).run();
                return string;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public a l(String str) {
        return new a(str);
    }

    public void m(com.launchdarkly.sdk.d dVar, String str) {
        p("LaunchDarkly", "anonKey_" + dVar.toString(), str);
    }
}
