package p300x;

import F.c;
import android.util.Size;

/* JADX INFO: compiled from: SurfaceConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class u0 {

    /* JADX INFO: compiled from: SurfaceConfig.java */
    public enum a {
        VGA(0),
        s720p(1),
        PREVIEW(2),
        s1440p(3),
        RECORD(4),
        MAXIMUM(5),
        ULTRA_MAXIMUM(6),
        NOT_SUPPORT(7);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f60085a;

        a(int i10) {
            this.f60085a = i10;
        }

        int b() {
            return this.f60085a;
        }
    }

    /* JADX INFO: compiled from: SurfaceConfig.java */
    public enum b {
        PRIV,
        YUV,
        JPEG,
        JPEG_R,
        RAW
    }

    u0() {
    }

    public static u0 a(b bVar, a aVar) {
        return new C5658f(bVar, aVar, 0L);
    }

    public static u0 b(b bVar, a aVar, long j10) {
        return new C5658f(bVar, aVar, j10);
    }

    public static b e(int i10) {
        if (i10 == 35) {
            return b.YUV;
        }
        if (i10 == 256) {
            return b.JPEG;
        }
        if (i10 == 4101) {
            return b.JPEG_R;
        }
        return i10 == 32 ? b.RAW : b.PRIV;
    }

    public static u0 h(int i10, int i11, Size size, v0 v0Var) {
        b bVarE = e(i11);
        a aVar = a.NOT_SUPPORT;
        int iB = c.b(size);
        if (i10 == 1) {
            if (iB <= c.b(v0Var.i(i11))) {
                aVar = a.s720p;
            } else if (iB <= c.b(v0Var.g(i11))) {
                aVar = a.s1440p;
            }
        } else if (iB <= c.b(v0Var.b())) {
            aVar = a.VGA;
        } else if (iB <= c.b(v0Var.e())) {
            aVar = a.PREVIEW;
        } else if (iB <= c.b(v0Var.f())) {
            aVar = a.RECORD;
        } else if (iB <= c.b(v0Var.c(i11))) {
            aVar = a.MAXIMUM;
        } else {
            Size sizeK = v0Var.k(i11);
            if (sizeK != null && iB <= c.b(sizeK)) {
                aVar = a.ULTRA_MAXIMUM;
            }
        }
        return a(bVarE, aVar);
    }

    public abstract a c();

    public abstract b d();

    public abstract long f();

    public final boolean g(u0 u0Var) {
        return u0Var.c().b() <= c().b() && u0Var.d() == d();
    }
}
