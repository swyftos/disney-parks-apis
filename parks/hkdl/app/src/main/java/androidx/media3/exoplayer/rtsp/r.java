package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.common.collect.j0;
import com.google.common.collect.l0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class r {
    public final h a;
    public final Uri b;

    public r(m mVar, a aVar, Uri uri) {
        com.google.common.base.p.e(aVar.i.containsKey("control"), "missing attribute control");
        this.a = b(aVar);
        this.b = a(mVar, uri, (String) t0.i((String) aVar.i.get("control")));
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

    /* JADX WARN: Code duplicated, block: B:65:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0161  */
    /* JADX WARN: Code duplicated, block: B:67:0x0163  */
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
        l0<String, String> l0VarA = aVar.a();
        switch (strA.hashCode()) {
            case -1664118616:
                if (strA.equals("video/3gpp")) {
                    bVar.F0(352).h0(288);
                }
                break;
            case -1662541442:
                if (strA.equals("video/hevc")) {
                    com.google.common.base.p.e(!l0VarA.isEmpty(), "missing attribute fmtp");
                    h(bVar, l0VarA);
                }
                break;
            case -1606874997:
                if (strA.equals("audio/amr-wb")) {
                    if (iD == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    com.google.common.base.p.e(z, "Multi channel AMR is not currently supported.");
                    com.google.common.base.p.e(!l0VarA.isEmpty(), "fmtp parameters must include octet-align.");
                    com.google.common.base.p.e(l0VarA.containsKey("octet-align"), "Only octet aligned mode is currently supported.");
                    com.google.common.base.p.e(!l0VarA.containsKey("interleaving"), "Interleaving mode is not currently supported.");
                }
                break;
            case -53558318:
                if (strA.equals("audio/mp4a-latm")) {
                    com.google.common.base.p.d(iD != -1);
                    com.google.common.base.p.e(!l0VarA.isEmpty(), "missing attribute fmtp");
                    if (str2.equals("MP4A-LATM")) {
                        com.google.common.base.p.e(l0VarA.containsKey("cpresent") && ((String) l0VarA.get("cpresent")).equals("0"), "Only supports cpresent=0 in AAC audio.");
                        String str3 = (String) l0VarA.get("config");
                        com.google.common.base.p.t(str3, "AAC audio stream must include config fmtp parameter");
                        com.google.common.base.p.l(str3.length() % 2 == 0, "Malformat MPEG4 config: %s", str3);
                        e7.a.b bVarE = e(str3);
                        bVar.z0(bVarE.a).T(bVarE.b).U(bVarE.c);
                    }
                    f(bVar, l0VarA, str2, iD, i3);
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
                    com.google.common.base.p.d(!l0VarA.isEmpty());
                    i(bVar, l0VarA);
                }
                break;
            case 1331836730:
                if (strA.equals("video/avc")) {
                    com.google.common.base.p.e(!l0VarA.isEmpty(), "missing attribute fmtp");
                    g(bVar, l0VarA);
                }
                break;
            case 1503095341:
                if (strA.equals("audio/3gpp")) {
                    if (iD == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    com.google.common.base.p.e(z, "Multi channel AMR is not currently supported.");
                    com.google.common.base.p.e(!l0VarA.isEmpty(), "fmtp parameters must include octet-align.");
                    com.google.common.base.p.e(l0VarA.containsKey("octet-align"), "Only octet aligned mode is currently supported.");
                    com.google.common.base.p.e(!l0VarA.containsKey("interleaving"), "Interleaving mode is not currently supported.");
                }
                break;
            case 1504891608:
                if (strA.equals("audio/opus")) {
                    com.google.common.base.p.d(iD != -1);
                    com.google.common.base.p.e(i3 == 48000, "Invalid OPUS clock rate.");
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
        com.google.common.base.p.d(i3 > 0);
        return new h(bVar.P(), i2, i3, l0VarA, str2);
    }

    private static byte[] c(String str) {
        byte[] bArrDecode = Base64.decode(str, 0);
        int length = bArrDecode.length;
        byte[] bArr = a6.g.a;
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

    private static e7.a.b e(String str) {
        z5.d0 d0Var = new z5.d0(t0.R(str));
        com.google.common.base.p.e(d0Var.h(1) == 0, "Only supports audio mux version 0.");
        com.google.common.base.p.e(d0Var.h(1) == 1, "Only supports allStreamsSameTimeFraming.");
        d0Var.r(6);
        com.google.common.base.p.e(d0Var.h(4) == 0, "Only supports one program.");
        com.google.common.base.p.e(d0Var.h(3) == 0, "Only supports one numLayer.");
        try {
            return e7.a.e(d0Var, false);
        } catch (x5.w e) {
            throw new IllegalArgumentException((Throwable) e);
        }
    }

    private static void f(androidx.media3.common.a.b bVar, l0<String, String> l0Var, String str, int i, int i2) {
        String str2 = (String) l0Var.get("profile-level-id");
        if (str2 == null && str.equals("MP4A-LATM")) {
            str2 = "30";
        }
        com.google.common.base.p.e((str2 == null || str2.isEmpty()) ? false : true, "missing profile-level-id param");
        bVar.U("mp4a.40." + str2);
        bVar.k0(j0.x(e7.a.a(i2, i)));
    }

    private static void g(androidx.media3.common.a.b bVar, l0<String, String> l0Var) {
        com.google.common.base.p.e(l0Var.containsKey("sprop-parameter-sets"), "missing sprop parameter");
        String[] strArrV1 = t0.v1((String) com.google.common.base.p.s((String) l0Var.get("sprop-parameter-sets")), ",");
        com.google.common.base.p.e(strArrV1.length == 2, "empty sprop value");
        j0 j0VarZ = j0.z(c(strArrV1[0]), c(strArrV1[1]));
        bVar.k0(j0VarZ);
        byte[] bArr = (byte[]) j0VarZ.get(0);
        a6.g.m mVarD = a6.g.D(bArr, a6.g.a.length, bArr.length);
        bVar.u0(mVarD.h);
        bVar.h0(mVarD.g);
        bVar.F0(mVarD.f);
        bVar.V(new x5.g.b().d(mVarD.q).c(mVarD.r).e(mVarD.s).g(mVarD.i + 8).b(mVarD.j + 8).a());
        String str = (String) l0Var.get("profile-level-id");
        if (str == null) {
            bVar.U(z5.j.g(mVarD.a, mVarD.b, mVarD.c));
            return;
        }
        bVar.U("avc1." + str);
    }

    private static void h(androidx.media3.common.a.b bVar, l0<String, String> l0Var) {
        if (l0Var.containsKey("sprop-max-don-diff")) {
            int i = Integer.parseInt((String) com.google.common.base.p.s((String) l0Var.get("sprop-max-don-diff")));
            com.google.common.base.p.g(i == 0, "non-zero sprop-max-don-diff %s is not supported", i);
        }
        com.google.common.base.p.e(l0Var.containsKey("sprop-vps"), "missing sprop-vps parameter");
        String str = (String) com.google.common.base.p.s((String) l0Var.get("sprop-vps"));
        com.google.common.base.p.e(l0Var.containsKey("sprop-sps"), "missing sprop-sps parameter");
        String str2 = (String) com.google.common.base.p.s((String) l0Var.get("sprop-sps"));
        com.google.common.base.p.e(l0Var.containsKey("sprop-pps"), "missing sprop-pps parameter");
        j0 j0VarA = j0.A(c(str), c(str2), c((String) com.google.common.base.p.s((String) l0Var.get("sprop-pps"))));
        bVar.k0(j0VarA);
        byte[] bArr = (byte[]) j0VarA.get(1);
        a6.g.h hVarV = a6.g.v(bArr, a6.g.a.length, bArr.length, (a6.g.k) null);
        bVar.u0(hVarV.l);
        bVar.h0(hVarV.i).F0(hVarV.h);
        bVar.V(new x5.g.b().d(hVarV.n).c(hVarV.o).e(hVarV.p).g(hVarV.e + 8).b(hVarV.f + 8).a());
        a6.g.c cVar = hVarV.c;
        if (cVar != null) {
            bVar.U(z5.j.i(cVar.a, cVar.b, cVar.c, cVar.d, cVar.e, cVar.f));
        }
    }

    private static void i(androidx.media3.common.a.b bVar, l0<String, String> l0Var) {
        String str = (String) l0Var.get("config");
        if (str != null) {
            byte[] bArrR = t0.R(str);
            bVar.k0(j0.x(bArrR));
            Pair pairZ = z5.j.z(bArrR);
            bVar.F0(((Integer) pairZ.first).intValue()).h0(((Integer) pairZ.second).intValue());
        } else {
            bVar.F0(352).h0(288);
        }
        String str2 = (String) l0Var.get("profile-level-id");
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
