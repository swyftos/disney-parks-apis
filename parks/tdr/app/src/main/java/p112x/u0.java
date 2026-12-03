package p112x;

import F.c;
import android.util.Size;

/* JADX INFO: compiled from: SurfaceConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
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
        final int f21290a;

        a(int i5) {
            this.f21290a = i5;
        }

        int b() {
            return this.f21290a;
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
        return new C1445f(bVar, aVar, 0L);
    }

    public static u0 b(b bVar, a aVar, long j5) {
        return new C1445f(bVar, aVar, j5);
    }

    public static b e(int i5) {
        if (i5 == 35) {
            return b.YUV;
        }
        if (i5 == 256) {
            return b.JPEG;
        }
        if (i5 == 4101) {
            return b.JPEG_R;
        }
        return i5 == 32 ? b.RAW : b.PRIV;
    }

    public static u0 h(int i5, int i6, Size size, v0 v0Var) {
        b bVarE = e(i6);
        a aVar = a.NOT_SUPPORT;
        int iB = c.b(size);
        if (i5 == 1) {
            if (iB <= c.b(v0Var.i(i6))) {
                aVar = a.s720p;
            } else if (iB <= c.b(v0Var.g(i6))) {
                aVar = a.s1440p;
            }
        } else if (iB <= c.b(v0Var.b())) {
            aVar = a.VGA;
        } else if (iB <= c.b(v0Var.e())) {
            aVar = a.PREVIEW;
        } else if (iB <= c.b(v0Var.f())) {
            aVar = a.RECORD;
        } else if (iB <= c.b(v0Var.c(i6))) {
            aVar = a.MAXIMUM;
        } else {
            Size sizeK = v0Var.k(i6);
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
