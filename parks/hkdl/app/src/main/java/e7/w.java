package e7;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class w {

    public static final class a {
        public long a;
    }

    private static boolean a(z5.e0 e0Var, z zVar, int i, long j) {
        int iK = k(e0Var, i);
        long j2 = zVar.j;
        return iK != -1 && (((j2 > 0L ? 1 : (j2 == 0L ? 0 : -1)) == 0 || ((j + ((long) iK)) > j2 ? 1 : ((j + ((long) iK)) == j2 ? 0 : -1)) >= 0) || iK >= zVar.a) && iK <= zVar.b;
    }

    private static boolean b(z5.e0 e0Var, int i) {
        return e0Var.Q() == z5.t0.x(e0Var.f(), i, e0Var.g() - 1, 0);
    }

    private static boolean c(z5.e0 e0Var, z zVar, boolean z, a aVar) {
        try {
            long jZ = e0Var.Z();
            if (!z) {
                jZ *= (long) zVar.b;
            }
            long j = zVar.j;
            if (j != 0 && jZ > j) {
                return false;
            }
            aVar.a = jZ;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean d(z5.e0 e0Var, z zVar, int i, a aVar) {
        int iG = e0Var.g();
        long jS = e0Var.S();
        long j = jS >>> 16;
        if (j != i) {
            return false;
        }
        return g((int) ((jS >> 4) & 15), zVar) && f((int) ((jS >> 1) & 7), zVar) && !(((jS & 1) > 1L ? 1 : ((jS & 1) == 1L ? 0 : -1)) == 0) && c(e0Var, zVar, ((j & 1) > 1L ? 1 : ((j & 1) == 1L ? 0 : -1)) == 0, aVar) && a(e0Var, zVar, (int) ((jS >> 12) & 15), aVar.a) && e(e0Var, zVar, (int) ((jS >> 8) & 15)) && b(e0Var, iG) && h(e0Var);
    }

    private static boolean e(z5.e0 e0Var, z zVar, int i) {
        int i2 = zVar.e;
        if (i == 0) {
            return true;
        }
        if (i <= 11) {
            return i == zVar.f;
        }
        if (i == 12) {
            return e0Var.Q() * 1000 == i2;
        }
        if (i <= 14) {
            int iY = e0Var.Y();
            if (i == 14) {
                iY *= 10;
            }
            if (iY == i2) {
                return true;
            }
        }
        return false;
    }

    private static boolean f(int i, z zVar) {
        return i == 0 || i == zVar.i;
    }

    private static boolean g(int i, z zVar) {
        if (i <= 7) {
            return i == zVar.g - 1;
        }
        return i <= 10 && zVar.g == 2;
    }

    private static boolean h(z5.e0 e0Var) {
        if (e0Var.a() == 0) {
            return true;
        }
        int iQ = e0Var.q();
        if ((iQ & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0) {
            return false;
        }
        int i = (iQ & 126) >> 1;
        if ((i < 2 || i > 7) && (i < 13 || i > 31)) {
            return true;
        }
        z5.v.f("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i);
        return false;
    }

    public static boolean i(r rVar, z zVar, int i, a aVar) throws IOException {
        long jL = rVar.l();
        z5.e0 e0Var = new z5.e0(17);
        rVar.f(e0Var.f(), 0, 2);
        if (e0Var.l() != i) {
            rVar.i();
            rVar.n((int) (jL - rVar.getPosition()));
            return false;
        }
        e0Var.e0(t.d(rVar, e0Var.f(), 2, 15) + 2);
        rVar.i();
        rVar.n((int) (jL - rVar.getPosition()));
        return d(e0Var, zVar, i, aVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public static long j(r rVar, z zVar) throws x5.w, IOException {
        rVar.i();
        rVar.n(1);
        byte[] bArr = new byte[1];
        rVar.f(bArr, 0, 1);
        boolean z = (bArr[0] & 1) == 1;
        rVar.n(2);
        int i = z ? 7 : 6;
        z5.e0 e0Var = new z5.e0(i);
        e0Var.e0(t.d(rVar, e0Var.f(), 0, i));
        rVar.i();
        a aVar = new a();
        if (c(e0Var, zVar, z, aVar)) {
            return aVar.a;
        }
        throw x5.w.a((String) null, (Throwable) null);
    }

    public static int k(z5.e0 e0Var, int i) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return e0Var.Q() + 1;
            case 7:
                return e0Var.Y() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }
}
