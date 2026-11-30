package com.launchdarkly.sdk.android;

import com.coroutines.MMEConstants;
import com.launchdarkly.sdk.LDContext;
import com.launchdarkly.sdk.LDValue;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.newrelic.agent.android.tracing.ActivityTrace;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class r implements s0 {
    private final n1 a;
    private final me0.e b;
    private final le0.c c;

    private static class a {
        com.launchdarkly.sdk.d a;
        Callable<String> b;
        Map<String, Callable<LDValue>> c;

        public a(com.launchdarkly.sdk.d dVar, Callable<String> callable, Map<String, Callable<LDValue>> map) {
            this.a = dVar;
            this.b = callable;
            this.c = map;
        }
    }

    public r(n1 n1Var, me0.e eVar, le0.c cVar) {
        this.a = n1Var;
        this.b = eVar;
        this.c = cVar;
    }

    public static /* synthetic */ LDValue j(r rVar) {
        rVar.getClass();
        return new com.launchdarkly.sdk.j().e("family", rVar.b.b()).e("name", rVar.b.c()).e("version", rVar.b.d()).a();
    }

    private LDContext n(a aVar) {
        try {
            com.launchdarkly.sdk.c cVarA = LDContext.a(aVar.a, aVar.b.call());
            for (Map.Entry<String, Callable<LDValue>> entry : aVar.c.entrySet()) {
                cVarA.j(entry.getKey(), entry.getValue().call());
            }
            return cVarA.b();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private List<a> o() {
        com.launchdarkly.sdk.d dVarD = com.launchdarkly.sdk.d.d("ld_application");
        HashMap map = new HashMap();
        map.put("envAttributesVersion", new Callable() { // from class: com.launchdarkly.sdk.android.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LDValue.t(ActivityTrace.TRACE_VERSION);
            }
        });
        map.put(DistributedTracing.NR_ID_ATTRIBUTE, new Callable() { // from class: com.launchdarkly.sdk.android.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LDValue.t(this.a.b.a().a());
            }
        });
        map.put("name", new Callable() { // from class: com.launchdarkly.sdk.android.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LDValue.t(this.a.b.a().b());
            }
        });
        map.put("version", new Callable() { // from class: com.launchdarkly.sdk.android.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LDValue.t(this.a.b.a().c());
            }
        });
        map.put("versionName", new Callable() { // from class: com.launchdarkly.sdk.android.n
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LDValue.t(this.a.b.a().d());
            }
        });
        map.put("locale", new Callable() { // from class: com.launchdarkly.sdk.android.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LDValue.t(this.a.b.getLocale());
            }
        });
        final com.launchdarkly.sdk.d dVarD2 = com.launchdarkly.sdk.d.d("ld_device");
        HashMap map2 = new HashMap();
        map2.put("envAttributesVersion", new Callable() { // from class: com.launchdarkly.sdk.android.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LDValue.t(ActivityTrace.TRACE_VERSION);
            }
        });
        map2.put("manufacturer", new Callable() { // from class: com.launchdarkly.sdk.android.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LDValue.t(this.a.b.getManufacturer());
            }
        });
        map2.put(MMEConstants.ML_MODEL, new Callable() { // from class: com.launchdarkly.sdk.android.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LDValue.t(this.a.b.getModel());
            }
        });
        map2.put("os", new Callable() { // from class: com.launchdarkly.sdk.android.h
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return r.j(this.a);
            }
        });
        return Arrays.asList(new a(dVarD, new Callable() { // from class: com.launchdarkly.sdk.android.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return i1.j(Objects.toString(this.a.b.a().a(), ""));
            }
        }, map), new a(dVarD2, new Callable() { // from class: com.launchdarkly.sdk.android.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.a.h(dVarD2);
            }
        }, map2));
    }

    @Override // com.launchdarkly.sdk.android.s0
    public LDContext a(LDContext lDContext) {
        com.launchdarkly.sdk.e eVarX = LDContext.x();
        eVarX.a(lDContext);
        for (a aVar : o()) {
            if (lDContext.l(aVar.a) == null) {
                eVarX.a(n(aVar));
            } else {
                le0.c cVar = this.c;
                com.launchdarkly.sdk.d dVar = aVar.a;
                cVar.p("Unable to automatically add environment attributes for kind:{}. {} already exists.", dVar, dVar);
            }
        }
        return eVarX.b();
    }
}
