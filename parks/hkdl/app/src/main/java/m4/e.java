package m4;

import android.annotation.SuppressLint;
import android.location.LocationRequest;
import android.os.Build;
import com.baidu.location.LocationConst;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import t4.j;
import t4.m;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f19807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f19808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f19809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f19810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f19811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final float f19812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final long f19813g;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Class<?> f19814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f19815b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Method f19816c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static Method f19817d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static Method f19818e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static Method f19819f;

        @SuppressLint({"BanUncheckedReflection"})
        public static Object a(e eVar, String str) {
            try {
                if (f19814a == null) {
                    f19814a = Class.forName("android.location.LocationRequest");
                }
                Method method = f19815b;
                Class cls = Long.TYPE;
                if (method == null) {
                    Method declaredMethod = f19814a.getDeclaredMethod("createFromDeprecatedProvider", String.class, cls, Float.TYPE, Boolean.TYPE);
                    f19815b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                Object objInvoke = f19815b.invoke(null, str, Long.valueOf(eVar.b()), Float.valueOf(eVar.e()), Boolean.FALSE);
                if (objInvoke == null) {
                    return null;
                }
                Method method2 = f19816c;
                Class cls2 = Integer.TYPE;
                if (method2 == null) {
                    Method declaredMethod2 = f19814a.getDeclaredMethod("setQuality", cls2);
                    f19816c = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                f19816c.invoke(objInvoke, Integer.valueOf(eVar.g()));
                if (f19817d == null) {
                    Method declaredMethod3 = f19814a.getDeclaredMethod("setFastestInterval", cls);
                    f19817d = declaredMethod3;
                    declaredMethod3.setAccessible(true);
                }
                f19817d.invoke(objInvoke, Long.valueOf(eVar.f()));
                if (eVar.d() < Integer.MAX_VALUE) {
                    if (f19818e == null) {
                        Method declaredMethod4 = f19814a.getDeclaredMethod("setNumUpdates", cls2);
                        f19818e = declaredMethod4;
                        declaredMethod4.setAccessible(true);
                    }
                    f19818e.invoke(objInvoke, Integer.valueOf(eVar.d()));
                }
                if (eVar.a() < Long.MAX_VALUE) {
                    if (f19819f == null) {
                        Method declaredMethod5 = f19814a.getDeclaredMethod("setExpireIn", cls);
                        f19819f = declaredMethod5;
                        declaredMethod5.setAccessible(true);
                    }
                    f19819f.invoke(objInvoke, Long.valueOf(eVar.a()));
                }
                return objInvoke;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }
    }

    private static class b {
        public static LocationRequest a(e eVar) {
            return new LocationRequest.Builder(eVar.b()).setQuality(eVar.g()).setMinUpdateIntervalMillis(eVar.f()).setDurationMillis(eVar.a()).setMaxUpdates(eVar.d()).setMinUpdateDistanceMeters(eVar.e()).setMaxUpdateDelayMillis(eVar.c()).build();
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f19820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f19821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f19822c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f19823d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f19824e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f19825f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f19826g;

        public c(long j6) {
            b(j6);
            this.f19821b = LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_NO_DATA;
            this.f19822c = Long.MAX_VALUE;
            this.f19823d = Integer.MAX_VALUE;
            this.f19824e = -1L;
            this.f19825f = 0.0f;
            this.f19826g = 0L;
        }

        public e a() {
            j.m((this.f19820a == Long.MAX_VALUE && this.f19824e == -1) ? false : true, "passive location requests must have an explicit minimum update interval");
            long j6 = this.f19820a;
            return new e(j6, this.f19821b, this.f19822c, this.f19823d, Math.min(this.f19824e, j6), this.f19825f, this.f19826g);
        }

        public c b(long j6) {
            this.f19820a = j.f(j6, 0L, Long.MAX_VALUE, "intervalMillis");
            return this;
        }

        public c c(float f6) {
            this.f19825f = f6;
            this.f19825f = j.d(f6, 0.0f, Float.MAX_VALUE, "minUpdateDistanceMeters");
            return this;
        }

        public c d(long j6) {
            this.f19824e = j.f(j6, 0L, Long.MAX_VALUE, "minUpdateIntervalMillis");
            return this;
        }

        public c e(int i6) {
            j.c(i6 == 104 || i6 == 102 || i6 == 100, "quality must be a defined QUALITY constant, not %d", Integer.valueOf(i6));
            this.f19821b = i6;
            return this;
        }
    }

    e(long j6, int i6, long j7, int i7, long j8, float f6, long j9) {
        this.f19808b = j6;
        this.f19807a = i6;
        this.f19809c = j8;
        this.f19810d = j7;
        this.f19811e = i7;
        this.f19812f = f6;
        this.f19813g = j9;
    }

    public long a() {
        return this.f19810d;
    }

    public long b() {
        return this.f19808b;
    }

    public long c() {
        return this.f19813g;
    }

    public int d() {
        return this.f19811e;
    }

    public float e() {
        return this.f19812f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f19807a == eVar.f19807a && this.f19808b == eVar.f19808b && this.f19809c == eVar.f19809c && this.f19810d == eVar.f19810d && this.f19811e == eVar.f19811e && Float.compare(eVar.f19812f, this.f19812f) == 0 && this.f19813g == eVar.f19813g;
    }

    public long f() {
        long j6 = this.f19809c;
        return j6 == -1 ? this.f19808b : j6;
    }

    public int g() {
        return this.f19807a;
    }

    public LocationRequest h() {
        return b.a(this);
    }

    public int hashCode() {
        int i6 = this.f19807a * 31;
        long j6 = this.f19808b;
        int i7 = (i6 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.f19809c;
        return i7 + ((int) (j7 ^ (j7 >>> 32)));
    }

    @SuppressLint({"NewApi"})
    public LocationRequest i(String str) {
        return Build.VERSION.SDK_INT >= 31 ? h() : d.a(a.a(this, str));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        if (this.f19808b != Long.MAX_VALUE) {
            sb.append("@");
            m.e(this.f19808b, sb);
            int i6 = this.f19807a;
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
        if (this.f19810d != Long.MAX_VALUE) {
            sb.append(", duration=");
            m.e(this.f19810d, sb);
        }
        if (this.f19811e != Integer.MAX_VALUE) {
            sb.append(", maxUpdates=");
            sb.append(this.f19811e);
        }
        long j6 = this.f19809c;
        if (j6 != -1 && j6 < this.f19808b) {
            sb.append(", minUpdateInterval=");
            m.e(this.f19809c, sb);
        }
        if (this.f19812f > 0.0d) {
            sb.append(", minUpdateDistance=");
            sb.append(this.f19812f);
        }
        if (this.f19813g / 2 > this.f19808b) {
            sb.append(", maxUpdateDelay=");
            m.e(this.f19813g, sb);
        }
        sb.append(']');
        return sb.toString();
    }
}
