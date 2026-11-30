package j7;

import androidx.security.crypto.MasterKey;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class w {

    public static final class a {
        public long a;
    }

    private static boolean a(h6.c0 c0Var, z zVar, int i, long j) {
        int iK = k(c0Var, i);
        long j2 = zVar.j;
        return iK != -1 && (((j2 > 0L ? 1 : (j2 == 0L ? 0 : -1)) == 0 || ((j + ((long) iK)) > j2 ? 1 : ((j + ((long) iK)) == j2 ? 0 : -1)) >= 0) || iK >= zVar.a) && iK <= zVar.b;
    }

    private static boolean b(h6.c0 c0Var, int i) {
        return c0Var.Q() == h6.q0.x(c0Var.f(), i, c0Var.g() - 1, 0);
    }

    private static boolean c(h6.c0 c0Var, z zVar, boolean z, a aVar) {
        try {
            long jZ = c0Var.Z();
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

    public static boolean d(h6.c0 c0Var, z zVar, int i, a aVar) {
        int iG = c0Var.g();
        long jS = c0Var.S();
        long j = jS >>> 16;
        if (j != i) {
            return false;
        }
        return g((int) ((jS >> 4) & 15), zVar) && f((int) ((jS >> 1) & 7), zVar) && !(((jS & 1) > 1L ? 1 : ((jS & 1) == 1L ? 0 : -1)) == 0) && c(c0Var, zVar, ((j & 1) > 1L ? 1 : ((j & 1) == 1L ? 0 : -1)) == 0, aVar) && a(c0Var, zVar, (int) ((jS >> 12) & 15), aVar.a) && e(c0Var, zVar, (int) ((jS >> 8) & 15)) && b(c0Var, iG) && h(c0Var);
    }

    private static boolean e(h6.c0 c0Var, z zVar, int i) {
        int i2 = zVar.e;
        if (i == 0) {
            return true;
        }
        if (i <= 11) {
            return i == zVar.f;
        }
        if (i == 12) {
            return c0Var.Q() * ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT == i2;
        }
        if (i <= 14) {
            int iY = c0Var.Y();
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

    private static boolean h(h6.c0 c0Var) {
        if (c0Var.a() == 0) {
            return true;
        }
        int iQ = c0Var.q();
        if ((iQ & 128) != 0) {
            return false;
        }
        int i = (iQ & 126) >> 1;
        if ((i < 2 || i > 7) && (i < 13 || i > 31)) {
            return true;
        }
        h6.t.f("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i);
        return false;
    }

    public static boolean i(r rVar, z zVar, int i, a aVar) throws IOException {
        long peekPosition = rVar.getPeekPosition();
        h6.c0 c0Var = new h6.c0(17);
        rVar.peekFully(c0Var.f(), 0, 2);
        if (c0Var.l() != i) {
            rVar.resetPeekPosition();
            rVar.advancePeekPosition((int) (peekPosition - rVar.getPosition()));
            return false;
        }
        c0Var.e0(t.d(rVar, c0Var.f(), 2, 15) + 2);
        rVar.resetPeekPosition();
        rVar.advancePeekPosition((int) (peekPosition - rVar.getPosition()));
        return d(c0Var, zVar, i, aVar);
    }

    public static long j(r rVar, z zVar) throws IOException {
        rVar.resetPeekPosition();
        rVar.advancePeekPosition(1);
        byte[] bArr = new byte[1];
        rVar.peekFully(bArr, 0, 1);
        boolean z = (bArr[0] & 1) == 1;
        rVar.advancePeekPosition(2);
        int i = z ? 7 : 6;
        h6.c0 c0Var = new h6.c0(i);
        c0Var.e0(t.d(rVar, c0Var.f(), 0, i));
        rVar.resetPeekPosition();
        a aVar = new a();
        if (c(c0Var, zVar, z, aVar)) {
            return aVar.a;
        }
        throw e6.w.a(null, null);
    }

    public static int k(h6.c0 c0Var, int i) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return c0Var.Q() + 1;
            case 7:
                return c0Var.Y() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE << (i - 8);
            default:
                return -1;
        }
    }
}
