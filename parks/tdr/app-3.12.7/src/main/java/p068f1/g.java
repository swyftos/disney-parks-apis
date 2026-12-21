package p068f1;

import J0.r;
import M0.G;
import M0.m;
import M0.v;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: StreamFormatChunk.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f33270a;

    public g(r rVar) {
        this.f33270a = rVar;
    }

    private static String a(int i10) {
        switch (i10) {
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

    private static String b(int i10) {
        if (i10 == 1) {
            return "audio/raw";
        }
        if (i10 == 85) {
            return "audio/mpeg";
        }
        if (i10 == 255) {
            return "audio/mp4a-latm";
        }
        if (i10 == 8192) {
            return "audio/ac3";
        }
        if (i10 != 8193) {
            return null;
        }
        return "audio/vnd.dts";
    }

    private static a c(v vVar) {
        vVar.V(4);
        int iU = vVar.u();
        int iU2 = vVar.u();
        vVar.V(4);
        int iU3 = vVar.u();
        String strA = a(iU3);
        if (strA != null) {
            r.b bVar = new r.b();
            bVar.t0(iU).Y(iU2).o0(strA);
            return new g(bVar.K());
        }
        m.h("StreamFormatChunk", "Ignoring track with unsupported compression " + iU3);
        return null;
    }

    public static a d(int i10, v vVar) {
        if (i10 == 2) {
            return c(vVar);
        }
        if (i10 == 1) {
            return e(vVar);
        }
        m.h("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + G.p0(i10));
        return null;
    }

    private static a e(v vVar) {
        int iZ = vVar.z();
        String strB = b(iZ);
        if (strB == null) {
            m.h("StreamFormatChunk", "Ignoring track with unsupported format tag " + iZ);
            return null;
        }
        int iZ2 = vVar.z();
        int iU = vVar.u();
        vVar.V(6);
        int iD0 = G.d0(vVar.z());
        int iZ3 = vVar.a() > 0 ? vVar.z() : 0;
        byte[] bArr = new byte[iZ3];
        vVar.l(bArr, 0, iZ3);
        r.b bVar = new r.b();
        bVar.o0(strB).N(iZ2).p0(iU);
        if ("audio/raw".equals(strB) && iD0 != 0) {
            bVar.i0(iD0);
        }
        if ("audio/mp4a-latm".equals(strB) && iZ3 > 0) {
            bVar.b0(AbstractC5173t.C(bArr));
        }
        return new g(bVar.K());
    }

    @Override // p068f1.a
    public int getType() {
        return 1718776947;
    }
}
