package q4;

import android.annotation.SuppressLint;
import android.location.LocationRequest;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import x4.j;
import x4.m;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f21150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f21151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f21152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f21153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f21154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final float f21155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final long f21156g;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Class<?> f21157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f21158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Method f21159c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static Method f21160d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static Method f21161e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static Method f21162f;

        @SuppressLint({"BanUncheckedReflection"})
        public static Object a(d dVar, String str) {
            try {
                if (f21157a == null) {
                    f21157a = Class.forName("android.location.LocationRequest");
                }
                Method method = f21158b;
                Class cls = Long.TYPE;
                if (method == null) {
                    Method declaredMethod = f21157a.getDeclaredMethod("createFromDeprecatedProvider", String.class, cls, Float.TYPE, Boolean.TYPE);
                    f21158b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                Object objInvoke = f21158b.invoke(null, str, Long.valueOf(dVar.b()), Float.valueOf(dVar.e()), Boolean.FALSE);
                if (objInvoke == null) {
                    return null;
                }
                Method method2 = f21159c;
                Class cls2 = Integer.TYPE;
                if (method2 == null) {
                    Method declaredMethod2 = f21157a.getDeclaredMethod("setQuality", cls2);
                    f21159c = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                f21159c.invoke(objInvoke, Integer.valueOf(dVar.g()));
                if (f21160d == null) {
                    Method declaredMethod3 = f21157a.getDeclaredMethod("setFastestInterval", cls);
                    f21160d = declaredMethod3;
                    declaredMethod3.setAccessible(true);
                }
                f21160d.invoke(objInvoke, Long.valueOf(dVar.f()));
                if (dVar.d() < Integer.MAX_VALUE) {
                    if (f21161e == null) {
                        Method declaredMethod4 = f21157a.getDeclaredMethod("setNumUpdates", cls2);
                        f21161e = declaredMethod4;
                        declaredMethod4.setAccessible(true);
                    }
                    f21161e.invoke(objInvoke, Integer.valueOf(dVar.d()));
                }
                if (dVar.a() < Long.MAX_VALUE) {
                    if (f21162f == null) {
                        Method declaredMethod5 = f21157a.getDeclaredMethod("setExpireIn", cls);
                        f21162f = declaredMethod5;
                        declaredMethod5.setAccessible(true);
                    }
                    f21162f.invoke(objInvoke, Long.valueOf(dVar.a()));
                }
                return objInvoke;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }
    }

    private static class b {
        public static LocationRequest a(d dVar) {
            return new LocationRequest.Builder(dVar.b()).setQuality(dVar.g()).setMinUpdateIntervalMillis(dVar.f()).setDurationMillis(dVar.a()).setMaxUpdates(dVar.d()).setMinUpdateDistanceMeters(dVar.e()).setMaxUpdateDelayMillis(dVar.c()).build();
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f21163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f21164b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f21165c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f21166d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f21167e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f21168f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f21169g;

        public c(long j6) {
            b(j6);
            this.f21164b = 102;
            this.f21165c = Long.MAX_VALUE;
            this.f21166d = Integer.MAX_VALUE;
            this.f21167e = -1L;
            this.f21168f = 0.0f;
            this.f21169g = 0L;
        }

        public d a() {
            j.m((this.f21163a == Long.MAX_VALUE && this.f21167e == -1) ? false : true, "passive location requests must have an explicit minimum update interval");
            long j6 = this.f21163a;
            return new d(j6, this.f21164b, this.f21165c, this.f21166d, Math.min(this.f21167e, j6), this.f21168f, this.f21169g);
        }

        public c b(long j6) {
            this.f21163a = j.f(j6, 0L, Long.MAX_VALUE, "intervalMillis");
            return this;
        }

        public c c(float f6) {
            this.f21168f = f6;
            this.f21168f = j.d(f6, 0.0f, Float.MAX_VALUE, "minUpdateDistanceMeters");
            return this;
        }

        public c d(long j6) {
            this.f21167e = j.f(j6, 0L, Long.MAX_VALUE, "minUpdateIntervalMillis");
            return this;
        }

        public c e(int i6) {
            j.c(i6 == 104 || i6 == 102 || i6 == 100, "quality must be a defined QUALITY constant, not %d", Integer.valueOf(i6));
            this.f21164b = i6;
            return this;
        }
    }

    d(long j6, int i6, long j7, int i7, long j8, float f6, long j9) {
        this.f21151b = j6;
        this.f21150a = i6;
        this.f21152c = j8;
        this.f21153d = j7;
        this.f21154e = i7;
        this.f21155f = f6;
        this.f21156g = j9;
    }

    public long a() {
        return this.f21153d;
    }

    public long b() {
        return this.f21151b;
    }

    public long c() {
        return this.f21156g;
    }

    public int d() {
        return this.f21154e;
    }

    public float e() {
        return this.f21155f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f21150a == dVar.f21150a && this.f21151b == dVar.f21151b && this.f21152c == dVar.f21152c && this.f21153d == dVar.f21153d && this.f21154e == dVar.f21154e && Float.compare(dVar.f21155f, this.f21155f) == 0 && this.f21156g == dVar.f21156g;
    }

    public long f() {
        long j6 = this.f21152c;
        return j6 == -1 ? this.f21151b : j6;
    }

    public int g() {
        return this.f21150a;
    }

    public LocationRequest h() {
        return b.a(this);
    }

    public int hashCode() {
        int i6 = this.f21150a * 31;
        long j6 = this.f21151b;
        int i7 = (i6 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.f21152c;
        return i7 + ((int) (j7 ^ (j7 >>> 32)));
    }

    @SuppressLint({"NewApi"})
    public LocationRequest i(String str) {
        return Build.VERSION.SDK_INT >= 31 ? h() : q4.c.a(a.a(this, str));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        if (this.f21151b != Long.MAX_VALUE) {
            sb.append("@");
            m.b(this.f21151b, sb);
            int i6 = this.f21150a;
            if (i6 == 100) {
                sb.append(" HIGH_ACCURACY");
            } else if (i6 == 102) {
                sb.append(" BALANCED");
            } else if (i6 == 104) {
                sb.append(" LOW_POWER");
            }
        } else {
            sb.append("PASSIVE");
        }
        if (this.f21153d != Long.MAX_VALUE) {
            sb.append(", duration=");
            m.b(this.f21153d, sb);
        }
        if (this.f21154e != Integer.MAX_VALUE) {
            sb.append(", maxUpdates=");
            sb.append(this.f21154e);
        }
        long j6 = this.f21152c;
        if (j6 != -1 && j6 < this.f21151b) {
            sb.append(", minUpdateInterval=");
            m.b(this.f21152c, sb);
        }
        if (this.f21155f > 0.0d) {
            sb.append(", minUpdateDistance=");
            sb.append(this.f21155f);
        }
        if (this.f21156g / 2 > this.f21151b) {
            sb.append(", maxUpdateDelay=");
            m.b(this.f21156g, sb);
        }
        sb.append(']');
        return sb.toString();
    }
}
