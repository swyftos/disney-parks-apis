package g7;

import com.google.common.collect.j0;
import z5.e0;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class g implements a {
    public final androidx.media3.common.a a;

    public g(androidx.media3.common.a aVar) {
        this.a = aVar;
    }

    private static String a(int i) {
        switch (i) {
            case 808802372:
            case 877677894:
            case 1145656883:
            case 1145656920:
            case 1482049860:
            case 1684633208:
            case 2021026148:
                return "video/mp4v-es";
            case 826496577:
            case 828601953:
            case 875967048:
                return "video/avc";
            case 842289229:
                return "video/mp42";
            case 859066445:
                return "video/mp43";
            case 1196444237:
            case 1735420525:
                return "video/mjpeg";
            default:
                return null;
        }
    }

    private static String b(int i) {
        if (i == 1) {
            return "audio/raw";
        }
        if (i == 85) {
            return "audio/mpeg";
        }
        if (i == 255) {
            return "audio/mp4a-latm";
        }
        if (i == 8192) {
            return "audio/ac3";
        }
        if (i != 8193) {
            return null;
        }
        return "audio/vnd.dts";
    }

    private static a c(e0 e0Var) {
        e0Var.g0(4);
        int iD = e0Var.D();
        int iD2 = e0Var.D();
        e0Var.g0(4);
        int iD3 = e0Var.D();
        String strA = a(iD3);
        if (strA != null) {
            androidx.media3.common.a.b bVar = new androidx.media3.common.a.b();
            bVar.F0(iD).h0(iD2).y0(strA);
            return new g(bVar.P());
        }
        v.h("StreamFormatChunk", "Ignoring track with unsupported compression " + iD3);
        return null;
    }

    public static a d(int i, e0 e0Var) {
        if (i == 2) {
            return c(e0Var);
        }
        if (i == 1) {
            return e(e0Var);
        }
        v.h("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + t0.w0(i));
        return null;
    }

    private static a e(e0 e0Var) {
        int I = e0Var.I();
        String strB = b(I);
        if (strB == null) {
            v.h("StreamFormatChunk", "Ignoring track with unsupported format tag " + I);
            return null;
        }
        int I2 = e0Var.I();
        int iD = e0Var.D();
        e0Var.g0(6);
        int iK0 = t0.k0(e0Var.I());
        int I3 = e0Var.a() > 0 ? e0Var.I() : 0;
        androidx.media3.common.a.b bVar = new androidx.media3.common.a.b();
        bVar.y0(strB).T(I2).z0(iD);
        if (strB.equals("audio/raw") && iK0 != 0) {
            bVar.s0(iK0);
        }
        if (strB.equals("audio/mp4a-latm") && I3 > 0) {
            byte[] bArr = new byte[I3];
            e0Var.u(bArr, 0, I3);
            bVar.k0(j0.x(bArr));
        }
        return new g(bVar.P());
    }

    @Override // g7.a
    public int getType() {
        return 1718776947;
    }
}
