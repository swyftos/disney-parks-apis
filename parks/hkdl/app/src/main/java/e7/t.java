package e7;

import com.baidu.platform.comapi.map.NodeType;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class t {
    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public static void a(boolean z, String str) throws x5.w {
        if (!z) {
            throw x5.w.a(str, (Throwable) null);
        }
    }

    public static int b(int i) {
        if (i == 20) {
            return 63750;
        }
        if (i == 30) {
            return 2250000;
        }
        switch (i) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return NodeType.E_PARTICLE;
            default:
                switch (i) {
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
                        return -2147483647;
                }
        }
    }

    public static boolean c(r rVar, byte[] bArr, int i, int i2, boolean z) throws IOException {
        try {
            return rVar.h(bArr, i, i2, z);
        } catch (EOFException e) {
            if (z) {
                return false;
            }
            throw e;
        }
    }

    public static int d(r rVar, byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        while (i3 < i2) {
            int iE = rVar.e(bArr, i + i3, i2 - i3);
            if (iE == -1) {
                break;
            }
            i3 += iE;
        }
        return i3;
    }

    public static boolean e(r rVar, byte[] bArr, int i, int i2) throws IOException {
        try {
            rVar.readFully(bArr, i, i2);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean f(r rVar, int i) throws IOException {
        try {
            rVar.o(i);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
