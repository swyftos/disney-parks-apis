package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import android.util.Base64;
import h6.q0;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class i {
    public final int a;
    public final String b;
    public final String c;
    public final String d;

    public i(int i, String str, String str2, String str3) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    private String b(u.a aVar) {
        return q0.G("Basic %s", Base64.encodeToString(u.d(aVar.a + ":" + aVar.b), 0));
    }

    private String c(u.a aVar, Uri uri, int i) throws e6.w {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            String strT = u.t(i);
            String strX1 = q0.x1(messageDigest.digest(u.d(aVar.a + ":" + this.b + ":" + aVar.b)));
            StringBuilder sb = new StringBuilder();
            sb.append(strT);
            sb.append(":");
            sb.append(uri);
            String strX2 = q0.x1(messageDigest.digest(u.d(strX1 + ":" + this.c + ":" + q0.x1(messageDigest.digest(u.d(sb.toString()))))));
            return this.d.isEmpty() ? q0.G("Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\"", aVar.a, this.b, this.c, uri, strX2) : q0.G("Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\", opaque=\"%s\"", aVar.a, this.b, this.c, uri, strX2, this.d);
        } catch (NoSuchAlgorithmException e) {
            throw e6.w.d(null, e);
        }
    }

    public String a(u.a aVar, Uri uri, int i) throws e6.w {
        int i2 = this.a;
        if (i2 == 1) {
            return b(aVar);
        }
        if (i2 == 2) {
            return c(aVar, uri, i);
        }
        throw e6.w.d(null, new UnsupportedOperationException());
    }
}
