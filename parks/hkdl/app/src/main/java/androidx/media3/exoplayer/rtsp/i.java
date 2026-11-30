package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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
        return t0.G("Basic %s", new Object[]{Base64.encodeToString(u.d(aVar.a + ":" + aVar.b), 0)});
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private String c(u.a aVar, Uri uri, int i) throws x5.w {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            String strT = u.t(i);
            String strB1 = t0.B1(messageDigest.digest(u.d(aVar.a + ":" + this.b + ":" + aVar.b)));
            StringBuilder sb = new StringBuilder();
            sb.append(strT);
            sb.append(":");
            sb.append(uri);
            String strB2 = t0.B1(messageDigest.digest(u.d(strB1 + ":" + this.c + ":" + t0.B1(messageDigest.digest(u.d(sb.toString()))))));
            return this.d.isEmpty() ? t0.G("Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\"", new Object[]{aVar.a, this.b, this.c, uri, strB2}) : t0.G("Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\", opaque=\"%s\"", new Object[]{aVar.a, this.b, this.c, uri, strB2, this.d});
        } catch (NoSuchAlgorithmException e) {
            throw x5.w.d((String) null, e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public String a(u.a aVar, Uri uri, int i) throws x5.w {
        int i2 = this.a;
        if (i2 == 1) {
            return b(aVar);
        }
        if (i2 == 2) {
            return c(aVar, uri, i);
        }
        throw x5.w.d((String) null, new UnsupportedOperationException());
    }
}
