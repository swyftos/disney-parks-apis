package org.chromium.net.impl;

import android.net.http.ConnectionMigrationOptions;
import android.net.http.DnsOptions;
import android.net.http.HttpEngine;
import android.net.http.QuicOptions;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.time.Duration;

/* JADX INFO: loaded from: classes10.dex */
@Instrumented
class f extends org.chromium.net.m {
    private final HttpEngine.Builder a;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[dq0.f.values().length];
            a = iArr;
            try {
                iArr[dq0.f.TRUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[dq0.f.FALSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[dq0.f.UNSET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public f(HttpEngine.Builder builder) {
        this.a = builder;
    }

    private static int h(dq0.f fVar) {
        int i = a.a[fVar.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                if (i == 3) {
                    return 0;
                }
                throw new AssertionError("Invalid OptionalBoolean value: " + String.valueOf(fVar));
            }
        }
        return i2;
    }

    public static ConnectionMigrationOptions i(dq0.d dVar) {
        ConnectionMigrationOptions.Builder builderA = e.a();
        builderA.setDefaultNetworkMigration(h(dVar.o()));
        builderA.setPathDegradationMigration(h(dVar.a()));
        dq0.f fVarN = dVar.n();
        builderA.setAllowNonDefaultNetworkUsage(h(fVarN));
        dq0.f fVar = dq0.f.TRUE;
        if (fVarN == fVar) {
            builderA.setPathDegradationMigration(h(fVar));
        }
        return builderA.build();
    }

    public static DnsOptions j(dq0.d dVar) {
        DnsOptions.StaleDnsOptions.Builder builderA = b.a();
        int iT = dVar.t();
        if (iT != -1) {
            builderA.setFreshLookupTimeout(Duration.ofMillis(iT));
        }
        int iV = dVar.v();
        if (iV != -1) {
            builderA.setMaxExpiredDelay(Duration.ofMillis(iV));
        }
        builderA.setAllowCrossNetworkUsage(h(dVar.s())).setUseStaleOnNameNotResolved(h(dVar.z()));
        DnsOptions.Builder builderA2 = c.a();
        builderA2.setUseHttpStackDnsResolver(h(dVar.b())).setStaleDns(h(dVar.u())).setStaleDnsOptions(builderA.build()).setPreestablishConnectionsToStaleDnsResults(h(dVar.r())).setPersistHostCache(h(dVar.y()));
        int iX = dVar.x();
        if (iX != -1) {
            builderA2.setPersistHostCachePeriod(Duration.ofMillis(iX));
        }
        return builderA2.build();
    }

    public static QuicOptions k(dq0.d dVar) {
        QuicOptions.Builder builderA = d.a();
        if (dVar.i() != null) {
            for (String str : dVar.i().split(MyPlansAnalytics.COMMA_SEPARATOR)) {
                builderA.addAllowedQuicHost(str);
            }
        }
        int iL = dVar.l();
        if (iL != -1) {
            builderA.setInMemoryServerConfigsCacheSize(iL);
        }
        String strB = dVar.B();
        if (strB != null) {
            builderA.setHandshakeUserAgent(strB);
        }
        int iJ = dVar.j();
        if (iJ != -1) {
            builderA.setIdleConnectionTimeout(Duration.ofSeconds(iJ));
        }
        return builderA.build();
    }

    @Override // org.chromium.net.m
    public org.chromium.net.i a() {
        return new i(this.a.build());
    }

    @Override // org.chromium.net.m
    public org.chromium.net.m b(boolean z) {
        this.a.setEnableBrotli(z);
        return this;
    }

    @Override // org.chromium.net.m
    public org.chromium.net.m c(boolean z) {
        this.a.setEnableHttp2(z);
        return this;
    }

    @Override // org.chromium.net.m
    public org.chromium.net.m d(int i, long j) {
        this.a.setEnableHttpCache(i, j);
        return this;
    }

    @Override // org.chromium.net.m
    public org.chromium.net.m e(boolean z) {
        this.a.setEnableQuic(z);
        return this;
    }

    @Override // org.chromium.net.m
    public org.chromium.net.m g(String str) {
        dq0.d dVar = new dq0.d(str);
        this.a.setConnectionMigrationOptions(i(dVar));
        this.a.setDnsOptions(j(dVar));
        this.a.setQuicOptions(k(dVar));
        return this;
    }
}
