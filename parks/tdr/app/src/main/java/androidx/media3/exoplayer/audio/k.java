package androidx.media3.exoplayer.audio;

import N0.G;
import java.math.RoundingMode;

/* JADX INFO: compiled from: DefaultAudioTrackBufferSizeProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class k implements DefaultAudioSink.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f10488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f10489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f10490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final int f10491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final int f10492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10494h;

    /* JADX INFO: compiled from: DefaultAudioTrackBufferSizeProvider.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f10495a = 250000;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f10496b = 750000;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f10497c = 4;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f10498d = 250000;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f10499e = 50000000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f10500f = 2;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f10501g = 4;

        public k h() {
            return new k(this);
        }
    }

    protected k(a aVar) {
        this.f10488b = aVar.f10495a;
        this.f10489c = aVar.f10496b;
        this.f10490d = aVar.f10497c;
        this.f10491e = aVar.f10498d;
        this.f10492f = aVar.f10499e;
        this.f10493g = aVar.f10500f;
        this.f10494h = aVar.f10501g;
    }

    protected static int b(int i5, int i6, int i7) {
        return y5.f.d(((((long) i5) * ((long) i6)) * ((long) i7)) / 1000000);
    }

    protected static int d(int i5) {
        if (i5 == 20) {
            return 63750;
        }
        if (i5 == 30) {
            return 2250000;
        }
        switch (i5) {
            case 5:
                return 80000;
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return 768000;
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return 192000;
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i5) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        throw new IllegalArgumentException();
                }
        }
    }

    @Override // androidx.media3.exoplayer.audio.DefaultAudioSink.e
    public int a(int i5, int i6, int i7, int i8, int i9, int i10, double d5) {
        return (((Math.max(i5, (int) (((double) c(i5, i6, i7, i8, i9, i10)) * d5)) + i8) - 1) / i8) * i8;
    }

    protected int c(int i5, int i6, int i7, int i8, int i9, int i10) {
        if (i7 == 0) {
            return g(i5, i9, i8);
        }
        if (i7 == 1) {
            return e(i6);
        }
        if (i7 == 2) {
            return f(i6, i10);
        }
        throw new IllegalArgumentException();
    }

    protected int e(int i5) {
        return y5.f.d((((long) this.f10492f) * ((long) d(i5))) / 1000000);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    protected int f(int i5, int i6) {
        int i7;
        int iD;
        int i8 = this.f10491e;
        if (i5 != 5) {
            if (i5 == 8) {
                i7 = this.f10494h;
            }
            if (i6 != -1) {
                iD = x5.c.b(i6, 8, RoundingMode.CEILING);
            } else {
                iD = d(i5);
            }
            return y5.f.d((((long) i8) * ((long) iD)) / 1000000);
        }
        i7 = this.f10493g;
        i8 *= i7;
        if (i6 != -1) {
            iD = x5.c.b(i6, 8, RoundingMode.CEILING);
        } else {
            iD = d(i5);
        }
        return y5.f.d((((long) i8) * ((long) iD)) / 1000000);
    }

    protected int g(int i5, int i6, int i7) {
        return G.o(i5 * this.f10490d, b(this.f10488b, i6, i7), b(this.f10489c, i6, i7));
    }
}
