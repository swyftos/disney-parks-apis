package x5;

import android.annotation.SuppressLint;
import android.media.AudioAttributes;
import android.os.Build;
import com.baidu.location.LocationClient;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f22940i = new d().a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f22941j = t0.F0(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f22942k = t0.F0(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f22943l = t0.F0(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f22944m = t0.F0(3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f22945n = t0.F0(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f22946o = t0.F0(5);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f22947p = t0.F0(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f22953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f22954g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AudioAttributes f22955h;

    private static final class b {
        @SuppressLint({"WrongConstant"})
        public static void b(AudioAttributes.Builder builder, int i6) {
            builder.setAllowedCapturePolicy(i6);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(AudioAttributes.Builder builder, boolean z6) {
            builder.setHapticChannelsMuted(z6);
        }
    }

    /* JADX INFO: renamed from: x5.c$c, reason: collision with other inner class name */
    private static final class C0301c {
        public static void a(AudioAttributes.Builder builder, boolean z6) {
            builder.setIsContentSpatialized(z6);
        }

        @SuppressLint({"WrongConstant"})
        public static void b(AudioAttributes.Builder builder, int i6) {
            builder.setSpatializationBehavior(i6);
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f22956a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f22957b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f22958c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f22959d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f22960e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f22961f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f22962g = true;

        public c a() {
            return new c(this.f22956a, this.f22957b, this.f22958c, this.f22959d, this.f22960e, this.f22961f, this.f22962g);
        }

        public d b(int i6) {
            this.f22956a = i6;
            return this;
        }

        public d c(int i6) {
            this.f22958c = i6;
            return this;
        }
    }

    public AudioAttributes a() {
        if (this.f22955h == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f22948a).setFlags(this.f22949b).setUsage(this.f22950c);
            int i6 = Build.VERSION.SDK_INT;
            b.b(usage, this.f22951d);
            b.c(usage, this.f22954g);
            if (i6 >= 32) {
                C0301c.b(usage, this.f22952e);
                C0301c.a(usage, this.f22953f);
            }
            this.f22955h = usage.build();
        }
        return this.f22955h;
    }

    public int b() {
        if ((this.f22949b & 1) == 1) {
            return 1;
        }
        switch (this.f22950c) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
            case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                return 5;
            case 6:
                return 2;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                return 10;
            case 12:
            default:
                return 3;
            case 13:
                return 1;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f22948a == cVar.f22948a && this.f22949b == cVar.f22949b && this.f22950c == cVar.f22950c && this.f22951d == cVar.f22951d && this.f22952e == cVar.f22952e && this.f22953f == cVar.f22953f && this.f22954g == cVar.f22954g) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((527 + this.f22948a) * 31) + this.f22949b) * 31) + this.f22950c) * 31) + this.f22951d) * 31) + this.f22952e) * 31) + (this.f22953f ? 1 : 0)) * 31) + (this.f22954g ? 1 : 0);
    }

    private c(int i6, int i7, int i8, int i9, int i10, boolean z6, boolean z7) {
        this.f22948a = i6;
        this.f22949b = i7;
        this.f22950c = i8;
        this.f22951d = i9;
        this.f22952e = i10;
        this.f22953f = z6;
        this.f22954g = z7;
    }
}
