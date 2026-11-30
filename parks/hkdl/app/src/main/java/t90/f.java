package t90;

import android.app.job.JobInfo;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class f {

    public static class a {
        private w90.a a;
        private Map<k90.e, b> b = new HashMap();

        public a a(k90.e eVar, b bVar) {
            this.b.put(eVar, bVar);
            return this;
        }

        public f b() {
            if (this.a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.b.keySet().size() < k90.e.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map<k90.e, b> map = this.b;
            this.b = new HashMap();
            return f.d(this.a, map);
        }

        public a c(w90.a aVar) {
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
            return new t90.c.b().c(Collections.EMPTY_SET);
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

    static f d(w90.a aVar, Map<k90.e, b> map) {
        return new t90.b(aVar, map);
    }

    public static f f(w90.a aVar) {
        return b().a(k90.e.DEFAULT, b.a().b(30000L).d(86400000L).a()).a(k90.e.HIGHEST, b.a().b(1000L).d(86400000L).a()).a(k90.e.VERY_LOW, b.a().b(86400000L).d(86400000L).c(i(c.DEVICE_IDLE)).a()).c(aVar).b();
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

    public JobInfo.Builder c(JobInfo.Builder builder, k90.e eVar, long j, int i) {
        builder.setMinimumLatency(g(eVar, j, i));
        j(builder, h().get(eVar).c());
        return builder;
    }

    abstract w90.a e();

    public long g(k90.e eVar, long j, int i) {
        long jA = j - e().a();
        b bVar = h().get(eVar);
        return Math.min(Math.max(a(i, bVar.b()), jA), bVar.d());
    }

    abstract Map<k90.e, b> h();
}
