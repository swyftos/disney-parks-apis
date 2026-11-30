package l7;

import com.google.common.collect.v0;
import h6.c0;
import h6.q0;
import h6.t;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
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

    private static a c(c0 c0Var) {
        c0Var.g0(4);
        int iD = c0Var.D();
        int iD2 = c0Var.D();
        c0Var.g0(4);
        int iD3 = c0Var.D();
        String strA = a(iD3);
        if (strA != null) {
            androidx.media3.common.a.b bVar = new androidx.media3.common.a.b();
            bVar.F0(iD).h0(iD2).y0(strA);
            return new g(bVar.P());
        }
        t.h("StreamFormatChunk", "Ignoring track with unsupported compression " + iD3);
        return null;
    }

    public static a d(int i, c0 c0Var) {
        if (i == 2) {
            return c(c0Var);
        }
        if (i == 1) {
            return e(c0Var);
        }
        t.h("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + q0.w0(i));
        return null;
    }

    private static a e(c0 c0Var) {
        int I = c0Var.I();
        String strB = b(I);
        if (strB == null) {
            t.h("StreamFormatChunk", "Ignoring track with unsupported format tag " + I);
            return null;
        }
        int I2 = c0Var.I();
        int iD = c0Var.D();
        c0Var.g0(6);
        int iK0 = q0.k0(c0Var.I());
        int I3 = c0Var.a() > 0 ? c0Var.I() : 0;
        androidx.media3.common.a.b bVar = new androidx.media3.common.a.b();
        bVar.y0(strB).T(I2).z0(iD);
        if (strB.equals("audio/raw") && iK0 != 0) {
            bVar.s0(iK0);
        }
        if (strB.equals("audio/mp4a-latm") && I3 > 0) {
            byte[] bArr = new byte[I3];
            c0Var.u(bArr, 0, I3);
            bVar.k0(v0.z(bArr));
        }
        return new g(bVar.P());
    }

    @Override // l7.a
    public int getType() {
        return 1718776947;
    }
}
