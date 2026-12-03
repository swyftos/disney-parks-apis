package p4;

import android.app.job.JobInfo;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: SchedulerConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class f {

    /* JADX INFO: compiled from: SchedulerConfig.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private s4.a f19331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<g4.e, b> f19332b = new HashMap();

        public a a(g4.e eVar, b bVar) {
            this.f19332b.put(eVar, bVar);
            return this;
        }

        public f b() {
            if (this.f19331a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.f19332b.keySet().size() < g4.e.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map<g4.e, b> map = this.f19332b;
            this.f19332b = new HashMap();
            return f.d(this.f19331a, map);
        }

        public a c(s4.a aVar) {
            this.f19331a = aVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: SchedulerConfig.java */
    public static abstract class b {

        /* JADX INFO: compiled from: SchedulerConfig.java */
        public static abstract class a {
            public abstract b a();

            public abstract a b(long j5);

            public abstract a c(Set<c> set);

            public abstract a d(long j5);
        }

        public static a a() {
            return new p4.c.b().c(Collections.EMPTY_SET);
        }

        abstract long b();

        abstract Set<c> c();

        abstract long d();
    }

    /* JADX INFO: compiled from: SchedulerConfig.java */
    public enum c {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    private long a(int i5, long j5) {
        int i6 = i5 - 1;
        return (long) (Math.pow(3.0d, i6) * j5 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j5 > 1 ? j5 : 2L) * ((long) i6))));
    }

    public static a b() {
        return new a();
    }

    static f d(s4.a aVar, Map<g4.e, b> map) {
        return new p4.b(aVar, map);
    }

    public static f f(s4.a aVar) {
        return b().a(g4.e.DEFAULT, b.a().b(30000L).d(86400000L).a()).a(g4.e.HIGHEST, b.a().b(1000L).d(86400000L).a()).a(g4.e.VERY_LOW, b.a().b(86400000L).d(86400000L).c(i(c.DEVICE_IDLE)).a()).c(aVar).b();
    }

    private static <T> Set<T> i(T... tArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(tArr)));
    }

    private void j(JobInfo.Builder builder, Set<c> set) {
        if (set.contains(c.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(c.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(c.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    public JobInfo.Builder c(JobInfo.Builder builder, g4.e eVar, long j5, int i5) {
        builder.setMinimumLatency(g(eVar, j5, i5));
        j(builder, h().get(eVar).c());
        return builder;
    }

    abstract s4.a e();

    public long g(g4.e eVar, long j5, int i5) {
        long jA = j5 - e().a();
        b bVar = h().get(eVar);
        return Math.min(Math.max(a(i5, bVar.b()), jA), bVar.d());
    }

    abstract Map<g4.e, b> h();
}
