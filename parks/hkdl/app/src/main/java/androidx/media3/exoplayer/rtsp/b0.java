package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.common.collect.j0;
import z5.q0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class b0 {
    public final long a;
    public final int b;
    public final Uri c;

    private b0(long j, int i, Uri uri) {
        this.a = j;
        this.b = i;
        this.c = uri;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public static j0<b0> a(String str, Uri uri) throws x5.w {
        j0.a aVar = new j0.a();
        String[] strArrV1 = t0.v1(str, ",");
        int length = strArrV1.length;
        int i = 0;
        while (i < length) {
            String str2 = strArrV1[i];
            String[] strArrV2 = t0.v1(str2, ";");
            int length2 = strArrV2.length;
            int i2 = i;
            long j = -9223372036854775807L;
            int i3 = 0;
            Uri uriB = null;
            int i4 = -1;
            while (true) {
                if (i3 < length2) {
                    String str3 = strArrV2[i3];
                    try {
                        String[] strArrW1 = t0.w1(str3, "=");
                        String str4 = strArrW1[0];
                        String str5 = strArrW1[1];
                        int iHashCode = str4.hashCode();
                        String[] strArr = strArrV1;
                        if (iHashCode != 113759) {
                            if (iHashCode != 116079) {
                                if (iHashCode != 1524180539 || !str4.equals("rtptime")) {
                                    throw x5.w.c(str4, (Throwable) null);
                                }
                                j = Long.parseLong(str5);
                                i3++;
                                strArrV1 = strArr;
                            } else {
                                if (!str4.equals(MapBundleKey.MapObjKey.OBJ_URL)) {
                                    throw x5.w.c(str4, (Throwable) null);
                                }
                                uriB = b(str5, uri);
                                i3++;
                                strArrV1 = strArr;
                            }
                        } else {
                            if (!str4.equals("seq")) {
                                throw x5.w.c(str4, (Throwable) null);
                            }
                            i4 = Integer.parseInt(str5);
                            i3++;
                            strArrV1 = strArr;
                        }
                    } catch (Exception e) {
                        throw x5.w.c(str3, e);
                    }
                } else {
                    String[] strArr2 = strArrV1;
                    if (uriB == null || uriB.getScheme() == null || (i4 == -1 && j == -9223372036854775807L)) {
                        throw x5.w.c(str2, (Throwable) null);
                    }
                    aVar.i(new b0(j, i4, uriB));
                    i = i2 + 1;
                    strArrV1 = strArr2;
                }
            }
        }
        return aVar.m();
    }

    static Uri b(String str, Uri uri) {
        com.google.common.base.p.d(((String) com.google.common.base.p.s(uri.getScheme())).equals("rtsp"));
        Uri uri2 = Uri.parse(str);
        if (uri2.isAbsolute()) {
            return uri2;
        }
        Uri uri3 = Uri.parse("rtsp://" + str);
        String string = uri.toString();
        if (((String) com.google.common.base.p.s(uri3.getHost())).equals(uri.getHost())) {
            return uri3;
        }
        if (string.endsWith("/")) {
            return q0.g(string, str);
        }
        return q0.g(string + "/", str);
    }
}
