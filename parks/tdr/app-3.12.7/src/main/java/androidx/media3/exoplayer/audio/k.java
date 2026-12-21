package androidx.media3.exoplayer.audio;

import M0.G;
import java.math.RoundingMode;

/* JADX INFO: compiled from: DefaultAudioTrackBufferSizeProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class k implements DefaultAudioSink.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f19840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f19841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f19842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final int f19843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final int f19844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f19845g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f19846h;

    /* JADX INFO: compiled from: DefaultAudioTrackBufferSizeProvider.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f19847a = 250000;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f19848b = 750000;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f19849c = 4;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f19850d = 250000;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f19851e = 50000000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f19852f = 2;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f19853g = 4;

        public k h() {
            return new k(this);
        }
    }

    protected k(a aVar) {
        this.f19840b = aVar.f19847a;
        this.f19841c = aVar.f19848b;
        this.f19842d = aVar.f19849c;
        this.f19843e = aVar.f19850d;
        this.f19844f = aVar.f19851e;
        this.f19845g = aVar.f19852f;
        this.f19846h = aVar.f19853g;
    }

    protected static int b(int i10, int i11, int i12) {
        return p306x5.f.d(((((long) i10) * ((long) i11)) * ((long) i12)) / 1000000);
    }

    protected static int d(int i10) {
        if (i10 == 20) {
            return 63750;
        }
        if (i10 == 30) {
            return 2250000;
        }
        switch (i10) {
            case 5:
                return 80000;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return 768000;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return 192000;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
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
                switch (i10) {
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
    public int a(int i10, int i11, int i12, int i13, int i14, int i15, double d10) {
        return (((Math.max(i10, (int) (((double) c(i10, i11, i12, i13, i14, i15)) * d10)) + i13) - 1) / i13) * i13;
    }

    protected int c(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (i12 == 0) {
            return g(i10, i14, i13);
        }
        if (i12 == 1) {
            return e(i11);
        }
        if (i12 == 2) {
            return f(i11, i15);
        }
        throw new IllegalArgumentException();
    }

    protected int e(int i10) {
        return p306x5.f.d((((long) this.f19844f) * ((long) d(i10))) / 1000000);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    protected int f(int i10, int i11) {
        int i12;
        int iD;
        int i13 = this.f19843e;
        if (i10 != 5) {
            if (i10 == 8) {
                i12 = this.f19846h;
            }
            if (i11 != -1) {
                iD = p293w5.c.b(i11, 8, RoundingMode.CEILING);
            } else {
                iD = d(i10);
            }
            return p306x5.f.d((((long) i13) * ((long) iD)) / 1000000);
        }
        i12 = this.f19845g;
        i13 *= i12;
        if (i11 != -1) {
            iD = p293w5.c.b(i11, 8, RoundingMode.CEILING);
        } else {
            iD = d(i10);
        }
        return p306x5.f.d((((long) i13) * ((long) iD)) / 1000000);
    }

    protected int g(int i10, int i11, int i12) {
        return G.o(i10 * this.f19842d, b(this.f19840b, i11, i12), b(this.f19841c, i11, i12));
    }
}
