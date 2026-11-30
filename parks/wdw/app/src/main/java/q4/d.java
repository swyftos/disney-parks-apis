package q4;

import android.annotation.SuppressLint;
import android.location.LocationRequest;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import x4.j;
import x4.m;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f20495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f20496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f20497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f20498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f20499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final float f20500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final long f20501g;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Class<?> f20502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f20503b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Method f20504c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static Method f20505d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static Method f20506e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static Method f20507f;

        @SuppressLint({"BanUncheckedReflection"})
        public static Object a(d dVar, String str) {
            try {
                if (f20502a == null) {
                    f20502a = Class.forName("android.location.LocationRequest");
                }
                Method method = f20503b;
                Class cls = Long.TYPE;
                if (method == null) {
                    Method declaredMethod = f20502a.getDeclaredMethod("createFromDeprecatedProvider", String.class, cls, Float.TYPE, Boolean.TYPE);
                    f20503b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                Object objInvoke = f20503b.invoke(null, str, Long.valueOf(dVar.b()), Float.valueOf(dVar.e()), Boolean.FALSE);
                if (objInvoke == null) {
                    return null;
                }
                Method method2 = f20504c;
                Class cls2 = Integer.TYPE;
                if (method2 == null) {
                    Method declaredMethod2 = f20502a.getDeclaredMethod("setQuality", cls2);
                    f20504c = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                f20504c.invoke(objInvoke, Integer.valueOf(dVar.g()));
                if (f20505d == null) {
                    Method declaredMethod3 = f20502a.getDeclaredMethod("setFastestInterval", cls);
                    f20505d = declaredMethod3;
                    declaredMethod3.setAccessible(true);
                }
                f20505d.invoke(objInvoke, Long.valueOf(dVar.f()));
                if (dVar.d() < Integer.MAX_VALUE) {
                    if (f20506e == null) {
                        Method declaredMethod4 = f20502a.getDeclaredMethod("setNumUpdates", cls2);
                        f20506e = declaredMethod4;
                        declaredMethod4.setAccessible(true);
                    }
                    f20506e.invoke(objInvoke, Integer.valueOf(dVar.d()));
                }
                if (dVar.a() < Long.MAX_VALUE) {
                    if (f20507f == null) {
                        Method declaredMethod5 = f20502a.getDeclaredMethod("setExpireIn", cls);
                        f20507f = declaredMethod5;
                        declaredMethod5.setAccessible(true);
                    }
                    f20507f.invoke(objInvoke, Long.valueOf(dVar.a()));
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
        private long f20508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f20509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f20510c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f20511d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f20512e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f20513f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f20514g;

        public c(long j6) {
            b(j6);
            this.f20509b = 102;
            this.f20510c = Long.MAX_VALUE;
            this.f20511d = Integer.MAX_VALUE;
            this.f20512e = -1L;
            this.f20513f = 0.0f;
            this.f20514g = 0L;
        }

        public d a() {
            j.m((this.f20508a == Long.MAX_VALUE && this.f20512e == -1) ? false : true, "passive location requests must have an explicit minimum update interval");
            long j6 = this.f20508a;
            return new d(j6, this.f20509b, this.f20510c, this.f20511d, Math.min(this.f20512e, j6), this.f20513f, this.f20514g);
        }

        public c b(long j6) {
            this.f20508a = j.f(j6, 0L, Long.MAX_VALUE, "intervalMillis");
            return this;
        }

        public c c(float f6) {
            this.f20513f = f6;
            this.f20513f = j.d(f6, 0.0f, Float.MAX_VALUE, "minUpdateDistanceMeters");
            return this;
        }

        public c d(long j6) {
            this.f20512e = j.f(j6, 0L, Long.MAX_VALUE, "minUpdateIntervalMillis");
            return this;
        }

        public c e(int i6) {
            j.c(i6 == 104 || i6 == 102 || i6 == 100, "quality must be a defined QUALITY constant, not %d", Integer.valueOf(i6));
            this.f20509b = i6;
            return this;
        }
    }

    d(long j6, int i6, long j7, int i7, long j8, float f6, long j9) {
        this.f20496b = j6;
        this.f20495a = i6;
        this.f20497c = j8;
        this.f20498d = j7;
        this.f20499e = i7;
        this.f20500f = f6;
        this.f20501g = j9;
    }

    public long a() {
        return this.f20498d;
    }

    public long b() {
        return this.f20496b;
    }

    public long c() {
        return this.f20501g;
    }

    public int d() {
        return this.f20499e;
    }

    public float e() {
        return this.f20500f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f20495a == dVar.f20495a && this.f20496b == dVar.f20496b && this.f20497c == dVar.f20497c && this.f20498d == dVar.f20498d && this.f20499e == dVar.f20499e && Float.compare(dVar.f20500f, this.f20500f) == 0 && this.f20501g == dVar.f20501g;
    }

    public long f() {
        long j6 = this.f20497c;
        return j6 == -1 ? this.f20496b : j6;
    }

    public int g() {
        return this.f20495a;
    }

    public LocationRequest h() {
        return b.a(this);
    }

    public int hashCode() {
        int i6 = this.f20495a * 31;
        long j6 = this.f20496b;
        int i7 = (i6 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.f20497c;
        return i7 + ((int) (j7 ^ (j7 >>> 32)));
    }

    @SuppressLint({"NewApi"})
    public LocationRequest i(String str) {
        return Build.VERSION.SDK_INT >= 31 ? h() : q4.c.a(a.a(this, str));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        if (this.f20496b != Long.MAX_VALUE) {
            sb.append("@");
            m.b(this.f20496b, sb);
            int i6 = this.f20495a;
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
        if (this.f20498d != Long.MAX_VALUE) {
            sb.append(", duration=");
            m.b(this.f20498d, sb);
        }
        if (this.f20499e != Integer.MAX_VALUE) {
            sb.append(", maxUpdates=");
            sb.append(this.f20499e);
        }
        long j6 = this.f20497c;
        if (j6 != -1 && j6 < this.f20496b) {
            sb.append(", minUpdateInterval=");
            m.b(this.f20497c, sb);
        }
        if (this.f20500f > 0.0d) {
            sb.append(", minUpdateDistance=");
            sb.append(this.f20500f);
        }
        if (this.f20501g / 2 > this.f20496b) {
            sb.append(", maxUpdateDelay=");
            m.b(this.f20501g, sb);
        }
        sb.append(']');
        return sb.toString();
    }
}
