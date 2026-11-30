package ka0;

import android.app.job.JobInfo;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes30.dex */
public abstract class f {

    public static class a {
        private na0.a a;
        private Map<ba0.e, b> b = new HashMap();

        public a a(ba0.e eVar, b bVar) {
            this.b.put(eVar, bVar);
            return this;
        }

        public f b() {
            if (this.a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.b.keySet().size() < ba0.e.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map<ba0.e, b> map = this.b;
            this.b = new HashMap();
            return f.d(this.a, map);
        }

        public a c(na0.a aVar) {
            this.a = aVar;
            return this;
        }
    }

    public static abstract class b {

        public static abstract class a {
            public abstract b a();

            public abstract a b(long j);

            public abstract a c(Set<c> set);

            public abstract a d(long j);
        }

        public static a a() {
            return new ka0.c.b().c(Collections.EMPTY_SET);
        }

        abstract long b();

        abstract Set<c> c();

        abstract long d();
    }

    public enum c {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    private long a(int i, long j) {
        int i2 = i - 1;
        return (long) (Math.pow(3.0d, i2) * j * Math.max(1.0d, Math.log(10000.0d) / Math.log((j > 1 ? j : 2L) * ((long) i2))));
    }

    public static a b() {
        return new a();
    }

    static f d(na0.a aVar, Map<ba0.e, b> map) {
        return new ka0.b(aVar, map);
    }

    public static f f(na0.a aVar) {
        return b().a(ba0.e.DEFAULT, b.a().b(30000L).d(86400000L).a()).a(ba0.e.HIGHEST, b.a().b(1000L).d(86400000L).a()).a(ba0.e.VERY_LOW, b.a().b(86400000L).d(86400000L).c(i(c.DEVICE_IDLE)).a()).c(aVar).b();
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

    public JobInfo.Builder c(JobInfo.Builder builder, ba0.e eVar, long j, int i) {
        builder.setMinimumLatency(g(eVar, j, i));
        j(builder, h().get(eVar).c());
        return builder;
    }

    abstract na0.a e();

    public long g(ba0.e eVar, long j, int i) {
        long time = j - e().getTime();
        b bVar = h().get(eVar);
        return Math.min(Math.max(a(i, bVar.b()), time), bVar.d());
    }

    abstract Map<ba0.e, b> h();
}
