package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import com.google.common.collect.v0;
import h6.n0;
import h6.q0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class b0 {
    public final long a;
    public final int b;
    public final Uri c;

    private b0(long j, int i, Uri uri) {
        this.a = j;
        this.b = i;
        this.c = uri;
    }

    public static v0<b0> a(String str, Uri uri) throws e6.w {
        v0.a aVar = new v0.a();
        String[] strArrS1 = q0.s1(str, ",");
        int length = strArrS1.length;
        int i = 0;
        while (i < length) {
            String str2 = strArrS1[i];
            String[] strArrS2 = q0.s1(str2, ";");
            int length2 = strArrS2.length;
            int i2 = i;
            long j = -9223372036854775807L;
            int i3 = 0;
            Uri uriB = null;
            int i4 = -1;
            while (true) {
                if (i3 < length2) {
                    String str3 = strArrS2[i3];
                    try {
                        String[] strArrT1 = q0.t1(str3, "=");
                        String str4 = strArrT1[0];
                        String str5 = strArrT1[1];
                        int iHashCode = str4.hashCode();
                        String[] strArr = strArrS1;
                        if (iHashCode != 113759) {
                            if (iHashCode != 116079) {
                                if (iHashCode != 1524180539 || !str4.equals("rtptime")) {
                                    throw e6.w.c(str4, null);
                                }
                                j = Long.parseLong(str5);
                                i3++;
                                strArrS1 = strArr;
                            } else {
                                if (!str4.equals("url")) {
                                    throw e6.w.c(str4, null);
                                }
                                uriB = b(str5, uri);
                                i3++;
                                strArrS1 = strArr;
                            }
                        } else {
                            if (!str4.equals("seq")) {
                                throw e6.w.c(str4, null);
                            }
                            i4 = Integer.parseInt(str5);
                            i3++;
                            strArrS1 = strArr;
                        }
                    } catch (Exception e) {
                        throw e6.w.c(str3, e);
                    }
                } else {
                    String[] strArr2 = strArrS1;
                    if (uriB == null || uriB.getScheme() == null || (i4 == -1 && j == -9223372036854775807L)) {
                        throw e6.w.c(str2, null);
                    }
                    aVar.i(new b0(j, i4, uriB));
                    i = i2 + 1;
                    strArrS1 = strArr2;
                }
            }
        }
        return aVar.m();
    }

    static Uri b(String str, Uri uri) {
        com.google.common.base.s.d(((String) com.google.common.base.s.s(uri.getScheme())).equals("rtsp"));
        Uri uri2 = Uri.parse(str);
        if (uri2.isAbsolute()) {
            return uri2;
        }
        Uri uri3 = Uri.parse("rtsp://" + str);
        String string = uri.toString();
        if (((String) com.google.common.base.s.s(uri3.getHost())).equals(uri.getHost())) {
            return uri3;
        }
        if (string.endsWith("/")) {
            return n0.g(string, str);
        }
        return n0.g(string + "/", str);
    }
}
