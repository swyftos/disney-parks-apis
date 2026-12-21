package J0;

import android.media.AudioAttributes;

/* JADX INFO: renamed from: J0.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioAttributes.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C0884c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0884c f3331g = new e().a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f3332h = M0.G.y0(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f3333i = M0.G.y0(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f3334j = M0.G.y0(2);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f3335k = M0.G.y0(3);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f3336l = M0.G.y0(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f3342f;

    /* JADX INFO: renamed from: J0.c$b */
    /* JADX INFO: compiled from: AudioAttributes.java */
    private static final class b {
        public static void a(AudioAttributes.Builder builder, int i10) {
            builder.setAllowedCapturePolicy(i10);
        }
    }

    /* JADX INFO: renamed from: J0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AudioAttributes.java */
    private static final class C0052c {
        public static void a(AudioAttributes.Builder builder, int i10) {
            builder.setSpatializationBehavior(i10);
        }
    }

    /* JADX INFO: renamed from: J0.c$d */
    /* JADX INFO: compiled from: AudioAttributes.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AudioAttributes f3343a;

        private d(C0884c c0884c) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(c0884c.f3337a).setFlags(c0884c.f3338b).setUsage(c0884c.f3339c);
            int i10 = M0.G.f7399a;
            if (i10 >= 29) {
                b.a(usage, c0884c.f3340d);
            }
            if (i10 >= 32) {
                C0052c.a(usage, c0884c.f3341e);
            }
            this.f3343a = usage.build();
        }
    }

    /* JADX INFO: renamed from: J0.c$e */
    /* JADX INFO: compiled from: AudioAttributes.java */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3344a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3345b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3346c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f3347d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f3348e = 0;

        public C0884c a() {
            return new C0884c(this.f3344a, this.f3345b, this.f3346c, this.f3347d, this.f3348e);
        }

        public e b(int i10) {
            this.f3344a = i10;
            return this;
        }

        public e c(int i10) {
            this.f3346c = i10;
            return this;
        }
    }

    public d a() {
        if (this.f3342f == null) {
            this.f3342f = new d();
        }
        return this.f3342f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0884c.class == obj.getClass()) {
            C0884c c0884c = (C0884c) obj;
            if (this.f3337a == c0884c.f3337a && this.f3338b == c0884c.f3338b && this.f3339c == c0884c.f3339c && this.f3340d == c0884c.f3340d && this.f3341e == c0884c.f3341e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f3337a) * 31) + this.f3338b) * 31) + this.f3339c) * 31) + this.f3340d) * 31) + this.f3341e;
    }

    private C0884c(int i10, int i11, int i12, int i13, int i14) {
        this.f3337a = i10;
        this.f3338b = i11;
        this.f3339c = i12;
        this.f3340d = i13;
        this.f3341e = i14;
    }
}
