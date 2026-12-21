package p261u;

import android.util.Rational;
import p146l0.h;

/* JADX INFO: compiled from: ViewPort.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f54771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rational f54772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f54773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f54774d;

    /* JADX INFO: compiled from: ViewPort.java */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rational f54776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f54777c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f54775a = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f54778d = 0;

        public a(Rational rational, int i10) {
            this.f54776b = rational;
            this.f54777c = i10;
        }

        public p0 a() {
            h.h(this.f54776b, "The crop aspect ratio must be set.");
            return new p0(this.f54775a, this.f54776b, this.f54777c, this.f54778d);
        }

        public a b(int i10) {
            this.f54778d = i10;
            return this;
        }

        public a c(int i10) {
            this.f54775a = i10;
            return this;
        }
    }

    p0(int i10, Rational rational, int i11, int i12) {
        this.f54771a = i10;
        this.f54772b = rational;
        this.f54773c = i11;
        this.f54774d = i12;
    }

    public Rational a() {
        return this.f54772b;
    }

    public int b() {
        return this.f54774d;
    }

    public int c() {
        return this.f54773c;
    }

    public int d() {
        return this.f54771a;
    }
}
