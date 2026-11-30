package se0;

import com.launchdarkly.sdk.LDValue;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class g {
    final boolean a;
    final LDValue b;

    static class a {
        final long a;
        final long b;
        final boolean c;

        a(long j, long j2, boolean z) {
            this.a = j;
            this.b = j2;
            this.c = z;
        }
    }

    private g(boolean z, LDValue lDValue) {
        this.a = z;
        this.b = lDValue;
    }

    private static com.launchdarkly.sdk.j a(String str, long j, h hVar) {
        return LDValue.c().e("kind", str).c("creationDate", j).d(DistributedTracing.NR_ID_ATTRIBUTE, LDValue.c().e("diagnosticId", hVar.a).e("sdkKeySuffix", hVar.b).a());
    }

    static g b(long j, h hVar, LDValue lDValue, LDValue lDValue2, LDValue lDValue3) {
        return new g(true, a("diagnostic-init", j, hVar).d("sdk", lDValue).d("configuration", lDValue2).d(AnalyticsAttribute.APPLICATION_PLATFORM_ATTRIBUTE, lDValue3).a());
    }

    static g c(long j, h hVar, long j2, long j3, long j4, long j5, List<a> list) {
        com.launchdarkly.sdk.j jVarC = a("diagnostic", j, hVar).c("dataSinceDate", j2).c("droppedEvents", j3).c("deduplicatedUsers", j4).c("eventsInLastBatch", j5);
        com.launchdarkly.sdk.a aVarB = LDValue.b();
        if (list != null) {
            for (a aVar : list) {
                aVarB.a(LDValue.c().c(AnalyticsAttribute.EVENT_TIMESTAMP_ATTRIBUTE, aVar.a).c("durationMillis", aVar.b).f("failed", aVar.c).a());
            }
        }
        jVarC.d("streamInits", aVarB.b());
        return new g(false, jVarC.a());
    }
}
