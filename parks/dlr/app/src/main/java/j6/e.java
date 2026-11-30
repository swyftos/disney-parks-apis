package j6;

import android.net.Uri;
import android.util.Base64;
import h6.q0;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class e extends b {
    private j e;
    private byte[] f;
    private int g;
    private int h;

    public e() {
        super(false);
    }

    @Override // j6.f
    public long b(j jVar) throws IOException {
        h(jVar);
        this.e = jVar;
        Uri uriNormalizeScheme = jVar.a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        com.google.common.base.s.l("data".equals(scheme), "Unsupported scheme: %s", scheme);
        String[] strArrS1 = q0.s1(uriNormalizeScheme.getSchemeSpecificPart(), ",");
        if (strArrS1.length != 2) {
            throw e6.w.b("Unexpected URI format: " + uriNormalizeScheme, null);
        }
        String str = strArrS1[1];
        if (strArrS1[0].contains(";base64")) {
            try {
                this.f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e) {
                throw e6.w.b("Error while parsing Base64 encoded string: " + str, e);
            }
        } else {
            this.f = q0.x0(URLDecoder.decode(str, StandardCharsets.US_ASCII.name()));
        }
        long j = jVar.g;
        byte[] bArr = this.f;
        if (j > bArr.length) {
            this.f = null;
            throw new g(2008);
        }
        int i = (int) j;
        this.g = i;
        int length = bArr.length - i;
        this.h = length;
        long j2 = jVar.h;
        if (j2 != -1) {
            this.h = (int) Math.min(length, j2);
        }
        i(jVar);
        long j3 = jVar.h;
        return j3 != -1 ? j3 : this.h;
    }

    @Override // j6.f
    public void close() {
        if (this.f != null) {
            this.f = null;
            g();
        }
        this.e = null;
    }

    @Override // j6.f
    public Uri getUri() {
        j jVar = this.e;
        if (jVar != null) {
            return jVar.a;
        }
        return null;
    }

    @Override // e6.h
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.h;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        System.arraycopy(q0.i(this.f), this.g, bArr, i, iMin);
        this.g += iMin;
        this.h -= iMin;
        f(iMin);
        return iMin;
    }
}
