package p098u;

import android.util.Rational;
import p062m0.h;

/* JADX INFO: compiled from: ViewPort.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f20090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rational f20091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20093d;

    /* JADX INFO: compiled from: ViewPort.java */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rational f20095b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f20096c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f20094a = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f20097d = 0;

        public a(Rational rational, int i5) {
            this.f20095b = rational;
            this.f20096c = i5;
        }

        public p0 a() {
            h.h(this.f20095b, "The crop aspect ratio must be set.");
            return new p0(this.f20094a, this.f20095b, this.f20096c, this.f20097d);
        }

        public a b(int i5) {
            this.f20097d = i5;
            return this;
        }

        public a c(int i5) {
            this.f20094a = i5;
            return this;
        }
    }

    p0(int i5, Rational rational, int i6, int i7) {
        this.f20090a = i5;
        this.f20091b = rational;
        this.f20092c = i6;
        this.f20093d = i7;
    }

    public Rational a() {
        return this.f20091b;
    }

    public int b() {
        return this.f20093d;
    }

    public int c() {
        return this.f20092c;
    }

    public int d() {
        return this.f20090a;
    }
}
