package se0;

import com.launchdarkly.sdk.LDValue;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class i {
    private final h a;
    private final long b;
    private final a c;
    private volatile long d;
    private final AtomicInteger e = new AtomicInteger(0);
    private final Object f = new Object();
    private ArrayList<g.a> g = new ArrayList<>();

    public static class a {
        final String a;
        final String b;
        final String c;
        final String d;
        final LDValue e;
        final Map<String, String> f;
        final List<LDValue> g;

        public a(String str, String str2, String str3, String str4, LDValue lDValue, Map<String, String> map, List<LDValue> list) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = lDValue;
            this.f = map == null ? Collections.EMPTY_MAP : new HashMap<>(map);
            this.g = list == null ? Collections.EMPTY_LIST : new ArrayList<>(list);
        }
    }

    public i(a aVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.d = jCurrentTimeMillis;
        this.b = jCurrentTimeMillis;
        this.a = new h(aVar.a);
        this.c = aVar;
    }

    private LDValue c() {
        com.launchdarkly.sdk.j jVarC = LDValue.c();
        for (LDValue lDValue : this.c.g) {
            if (lDValue != null && lDValue.h() == com.launchdarkly.sdk.i.OBJECT) {
                for (String str : lDValue.n()) {
                    for (f fVar : f.values()) {
                        if (fVar.name.equals(str)) {
                            LDValue lDValueG = lDValue.g(str);
                            if (lDValueG.h() != fVar.type) {
                                break;
                            }
                            jVarC.d(str, lDValueG);
                            break;
                        }
                    }
                }
            }
        }
        return jVarC.a();
    }

    private LDValue d() {
        com.launchdarkly.sdk.j jVarE = LDValue.c().e("name", this.c.d).e("osArch", System.getProperty("os.arch")).e(AnalyticsAttribute.OS_VERSION_ATTRIBUTE, System.getProperty("os.version"));
        LDValue lDValue = this.c.e;
        if (lDValue != null) {
            for (String str : lDValue.n()) {
                jVarE.d(str, this.c.e.g(str));
            }
        }
        return jVarE.a();
    }

    private LDValue e() {
        com.launchdarkly.sdk.j jVarE = LDValue.c().e("name", this.c.b).e("version", this.c.c);
        for (Map.Entry<String, String> entry : this.c.f.entrySet()) {
            if (entry.getKey().equalsIgnoreCase("x-launchdarkly-wrapper")) {
                if (entry.getValue().contains("/")) {
                    jVarE.e("wrapperName", entry.getValue().substring(0, entry.getValue().indexOf("/")));
                    jVarE.e("wrapperVersion", entry.getValue().substring(entry.getValue().indexOf("/") + 1));
                } else {
                    jVarE.e("wrapperName", entry.getValue());
                }
            }
        }
        return jVarE.a();
    }

    public g a(long j, long j2) {
        ArrayList<g.a> arrayList;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.f) {
            arrayList = this.g;
            this.g = new ArrayList<>();
        }
        g gVarC = g.c(jCurrentTimeMillis, this.a, this.d, j, j2, this.e.getAndSet(0), arrayList);
        this.d = jCurrentTimeMillis;
        return gVarC;
    }

    public g b() {
        return g.b(this.b, this.a, e(), c(), d());
    }

    public void f(int i) {
        this.e.set(i);
    }

    public void g(long j, long j2, boolean z) {
        synchronized (this.f) {
            this.g.add(new g.a(j, j2, z));
        }
    }
}
