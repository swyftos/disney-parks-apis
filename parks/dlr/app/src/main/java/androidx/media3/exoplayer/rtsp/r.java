package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.common.collect.v0;
import com.google.common.collect.x0;
import h6.q0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class r {
    public final h a;
    public final Uri b;

    public r(m mVar, a aVar, Uri uri) {
        com.google.common.base.s.e(aVar.i.containsKey("control"), "missing attribute control");
        this.a = b(aVar);
        this.b = a(mVar, uri, (String) q0.i((String) aVar.i.get("control")));
    }

    private static Uri a(m mVar, Uri uri, String str) {
        Uri uri2 = Uri.parse(str);
        if (uri2.isAbsolute()) {
            return uri2;
        }
        if (!TextUtils.isEmpty(mVar.d("Content-Base"))) {
            uri = Uri.parse(mVar.d("Content-Base"));
        } else if (!TextUtils.isEmpty(mVar.d("Content-Location"))) {
            uri = Uri.parse(mVar.d("Content-Location"));
        }
        return str.equals("*") ? uri : uri.buildUpon().appendEncodedPath(str).build();
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0163 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0165  */
    /* JADX WARN: Code duplicated, block: B:67:0x0167  */
    static h b(a aVar) {
        int iD;
        String str;
        boolean z;
        androidx.media3.common.a.b bVar = new androidx.media3.common.a.b();
        int i = aVar.e;
        if (i > 0) {
            bVar.S(i);
        }
        a.c cVar = aVar.j;
        int i2 = cVar.a;
        String str2 = cVar.b;
        String strA = h.a(str2);
        bVar.y0(strA);
        int i3 = aVar.j.c;
        if ("audio".equals(aVar.a)) {
            iD = d(aVar.j.d, strA);
            bVar.z0(i3).T(iD);
        } else {
            iD = -1;
        }
        x0<String, String> x0VarA = aVar.a();
        switch (strA.hashCode()) {
            case -1664118616:
                if (strA.equals("video/3gpp")) {
                    bVar.F0(352).h0(288);
                }
                break;
            case -1662541442:
                if (strA.equals("video/hevc")) {
                    com.google.common.base.s.e(!x0VarA.isEmpty(), "missing attribute fmtp");
                    h(bVar, x0VarA);
                }
                break;
            case -1606874997:
                if (strA.equals("audio/amr-wb")) {
                    if (iD == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    com.google.common.base.s.e(z, "Multi channel AMR is not currently supported.");
                    com.google.common.base.s.e(!x0VarA.isEmpty(), "fmtp parameters must include octet-align.");
                    com.google.common.base.s.e(x0VarA.containsKey("octet-align"), "Only octet aligned mode is currently supported.");
                    com.google.common.base.s.e(!x0VarA.containsKey("interleaving"), "Interleaving mode is not currently supported.");
                }
                break;
            case -53558318:
                if (strA.equals("audio/mp4a-latm")) {
                    com.google.common.base.s.d(iD != -1);
                    com.google.common.base.s.e(!x0VarA.isEmpty(), "missing attribute fmtp");
                    if (str2.equals("MP4A-LATM")) {
                        com.google.common.base.s.e(x0VarA.containsKey("cpresent") && ((String) x0VarA.get("cpresent")).equals("0"), "Only supports cpresent=0 in AAC audio.");
                        String str3 = (String) x0VarA.get("config");
                        com.google.common.base.s.t(str3, "AAC audio stream must include config fmtp parameter");
                        com.google.common.base.s.l(str3.length() % 2 == 0, "Malformat MPEG4 config: %s", str3);
                        j7.a.b bVarE = e(str3);
                        bVar.z0(bVarE.a).T(bVarE.b).U(bVarE.c);
                    }
                    f(bVar, x0VarA, str2, iD, i3);
                }
                break;
            case 187078296:
                str = "audio/ac3";
                strA.equals(str);
                break;
            case 187094639:
                if (strA.equals("audio/raw")) {
                    bVar.s0(h.b(str2));
                }
                break;
            case 1187890754:
                if (strA.equals("video/mp4v-es")) {
                    com.google.common.base.s.d(!x0VarA.isEmpty());
                    i(bVar, x0VarA);
                }
                break;
            case 1331836730:
                if (strA.equals("video/avc")) {
                    com.google.common.base.s.e(!x0VarA.isEmpty(), "missing attribute fmtp");
                    g(bVar, x0VarA);
                }
                break;
            case 1503095341:
                if (strA.equals("audio/3gpp")) {
                    if (iD == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    com.google.common.base.s.e(z, "Multi channel AMR is not currently supported.");
                    com.google.common.base.s.e(!x0VarA.isEmpty(), "fmtp parameters must include octet-align.");
                    com.google.common.base.s.e(x0VarA.containsKey("octet-align"), "Only octet aligned mode is currently supported.");
                    com.google.common.base.s.e(!x0VarA.containsKey("interleaving"), "Interleaving mode is not currently supported.");
                }
                break;
            case 1504891608:
                if (strA.equals("audio/opus")) {
                    com.google.common.base.s.d(iD != -1);
                    com.google.common.base.s.e(i3 == 48000, "Invalid OPUS clock rate.");
                }
                break;
            case 1599127256:
                if (strA.equals("video/x-vnd.on2.vp8")) {
                    bVar.F0(320).h0(240);
                }
                break;
            case 1599127257:
                if (strA.equals("video/x-vnd.on2.vp9")) {
                    bVar.F0(320).h0(240);
                }
                break;
            case 1903231877:
                str = "audio/g711-alaw";
                strA.equals(str);
                break;
            case 1903589369:
                str = "audio/g711-mlaw";
                strA.equals(str);
                break;
        }
        com.google.common.base.s.d(i3 > 0);
        return new h(bVar.P(), i2, i3, x0VarA, str2);
    }

    private static byte[] c(String str) {
        byte[] bArrDecode = Base64.decode(str, 0);
        int length = bArrDecode.length;
        byte[] bArr = i6.g.a;
        byte[] bArr2 = new byte[length + bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        System.arraycopy(bArrDecode, 0, bArr2, bArr.length, bArrDecode.length);
        return bArr2;
    }

    private static int d(int i, String str) {
        if (i != -1) {
            return i;
        }
        return str.equals("audio/ac3") ? 6 : 1;
    }

    private static j7.a.b e(String str) {
        h6.b0 b0Var = new h6.b0(q0.R(str));
        com.google.common.base.s.e(b0Var.h(1) == 0, "Only supports audio mux version 0.");
        com.google.common.base.s.e(b0Var.h(1) == 1, "Only supports allStreamsSameTimeFraming.");
        b0Var.r(6);
        com.google.common.base.s.e(b0Var.h(4) == 0, "Only supports one program.");
        com.google.common.base.s.e(b0Var.h(3) == 0, "Only supports one numLayer.");
        try {
            return j7.a.e(b0Var, false);
        } catch (e6.w e) {
            throw new IllegalArgumentException(e);
        }
    }

    private static void f(androidx.media3.common.a.b bVar, x0<String, String> x0Var, String str, int i, int i2) {
        String str2 = (String) x0Var.get("profile-level-id");
        if (str2 == null && str.equals("MP4A-LATM")) {
            str2 = "30";
        }
        com.google.common.base.s.e((str2 == null || str2.isEmpty()) ? false : true, "missing profile-level-id param");
        bVar.U("mp4a.40." + str2);
        bVar.k0(v0.z(j7.a.a(i2, i)));
    }

    private static void g(androidx.media3.common.a.b bVar, x0<String, String> x0Var) {
        com.google.common.base.s.e(x0Var.containsKey("sprop-parameter-sets"), "missing sprop parameter");
        String[] strArrS1 = q0.s1((String) com.google.common.base.s.s((String) x0Var.get("sprop-parameter-sets")), ",");
        com.google.common.base.s.e(strArrS1.length == 2, "empty sprop value");
        v0 v0VarA = v0.A(c(strArrS1[0]), c(strArrS1[1]));
        bVar.k0(v0VarA);
        byte[] bArr = v0VarA.get(0);
        i6.g.m mVarD = i6.g.D(bArr, i6.g.a.length, bArr.length);
        bVar.u0(mVarD.h);
        bVar.h0(mVarD.g);
        bVar.F0(mVarD.f);
        bVar.V(new e6.g.b().d(mVarD.q).c(mVarD.r).e(mVarD.s).g(mVarD.i + 8).b(mVarD.j + 8).a());
        String str = (String) x0Var.get("profile-level-id");
        if (str == null) {
            bVar.U(h6.h.g(mVarD.a, mVarD.b, mVarD.c));
            return;
        }
        bVar.U("avc1." + str);
    }

    private static void h(androidx.media3.common.a.b bVar, x0<String, String> x0Var) {
        if (x0Var.containsKey("sprop-max-don-diff")) {
            int i = Integer.parseInt((String) com.google.common.base.s.s((String) x0Var.get("sprop-max-don-diff")));
            com.google.common.base.s.g(i == 0, "non-zero sprop-max-don-diff %s is not supported", i);
        }
        com.google.common.base.s.e(x0Var.containsKey("sprop-vps"), "missing sprop-vps parameter");
        String str = (String) com.google.common.base.s.s((String) x0Var.get("sprop-vps"));
        com.google.common.base.s.e(x0Var.containsKey("sprop-sps"), "missing sprop-sps parameter");
        String str2 = (String) com.google.common.base.s.s((String) x0Var.get("sprop-sps"));
        com.google.common.base.s.e(x0Var.containsKey("sprop-pps"), "missing sprop-pps parameter");
        v0 v0VarB = v0.B(c(str), c(str2), c((String) com.google.common.base.s.s((String) x0Var.get("sprop-pps"))));
        bVar.k0(v0VarB);
        byte[] bArr = v0VarB.get(1);
        i6.g.h hVarV = i6.g.v(bArr, i6.g.a.length, bArr.length, null);
        bVar.u0(hVarV.l);
        bVar.h0(hVarV.i).F0(hVarV.h);
        bVar.V(new e6.g.b().d(hVarV.n).c(hVarV.o).e(hVarV.p).g(hVarV.e + 8).b(hVarV.f + 8).a());
        i6.g.c cVar = hVarV.c;
        if (cVar != null) {
            bVar.U(h6.h.i(cVar.a, cVar.b, cVar.c, cVar.d, cVar.e, cVar.f));
        }
    }

    private static void i(androidx.media3.common.a.b bVar, x0<String, String> x0Var) {
        String str = (String) x0Var.get("config");
        if (str != null) {
            byte[] bArrR = q0.R(str);
            bVar.k0(v0.z(bArrR));
            Pair<Integer, Integer> pairZ = h6.h.z(bArrR);
            bVar.F0(((Integer) pairZ.first).intValue()).h0(((Integer) pairZ.second).intValue());
        } else {
            bVar.F0(352).h0(288);
        }
        String str2 = (String) x0Var.get("profile-level-id");
        StringBuilder sb = new StringBuilder();
        sb.append("mp4v.");
        if (str2 == null) {
            str2 = "1";
        }
        sb.append(str2);
        bVar.U(sb.toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r.class == obj.getClass()) {
            r rVar = (r) obj;
            if (this.a.equals(rVar.a) && this.b.equals(rVar.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((217 + this.a.hashCode()) * 31) + this.b.hashCode();
    }
}
