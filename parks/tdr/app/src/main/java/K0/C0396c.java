package K0;

import android.media.AudioAttributes;

/* JADX INFO: renamed from: K0.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioAttributes.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0396c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0396c f1776g = new e().a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f1777h = N0.G.y0(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f1778i = N0.G.y0(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f1779j = N0.G.y0(2);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f1780k = N0.G.y0(3);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f1781l = N0.G.y0(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f1787f;

    /* JADX INFO: renamed from: K0.c$b */
    /* JADX INFO: compiled from: AudioAttributes.java */
    private static final class b {
        public static void a(AudioAttributes.Builder builder, int i5) {
            builder.setAllowedCapturePolicy(i5);
        }
    }

    /* JADX INFO: renamed from: K0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AudioAttributes.java */
    private static final class C0028c {
        public static void a(AudioAttributes.Builder builder, int i5) {
            builder.setSpatializationBehavior(i5);
        }
    }

    /* JADX INFO: renamed from: K0.c$d */
    /* JADX INFO: compiled from: AudioAttributes.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AudioAttributes f1788a;

        private d(C0396c c0396c) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(c0396c.f1782a).setFlags(c0396c.f1783b).setUsage(c0396c.f1784c);
            int i5 = N0.G.f3052a;
            if (i5 >= 29) {
                b.a(usage, c0396c.f1785d);
            }
            if (i5 >= 32) {
                C0028c.a(usage, c0396c.f1786e);
            }
            this.f1788a = usage.build();
        }
    }

    /* JADX INFO: renamed from: K0.c$e */
    /* JADX INFO: compiled from: AudioAttributes.java */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f1789a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1790b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f1791c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f1792d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f1793e = 0;

        public C0396c a() {
            return new C0396c(this.f1789a, this.f1790b, this.f1791c, this.f1792d, this.f1793e);
        }

        public e b(int i5) {
            this.f1789a = i5;
            return this;
        }

        public e c(int i5) {
            this.f1791c = i5;
            return this;
        }
    }

    public d a() {
        if (this.f1787f == null) {
            this.f1787f = new d();
        }
        return this.f1787f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0396c.class == obj.getClass()) {
            C0396c c0396c = (C0396c) obj;
            if (this.f1782a == c0396c.f1782a && this.f1783b == c0396c.f1783b && this.f1784c == c0396c.f1784c && this.f1785d == c0396c.f1785d && this.f1786e == c0396c.f1786e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f1782a) * 31) + this.f1783b) * 31) + this.f1784c) * 31) + this.f1785d) * 31) + this.f1786e;
    }

    private C0396c(int i5, int i6, int i7, int i8, int i9) {
        this.f1782a = i5;
        this.f1783b = i6;
        this.f1784c = i7;
        this.f1785d = i8;
        this.f1786e = i9;
    }
}
