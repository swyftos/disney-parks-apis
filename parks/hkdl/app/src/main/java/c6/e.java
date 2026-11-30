package c6;

import android.net.Uri;
import android.util.Base64;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class e extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k f10876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f10877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10878g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f10879h;

    public e() {
        super(false);
    }

    @Override // c6.g
    public void close() {
        if (this.f10877f != null) {
            this.f10877f = null;
            r();
        }
        this.f10876e = null;
    }

    @Override // c6.g
    public Uri getUri() {
        k kVar = this.f10876e;
        if (kVar != null) {
            return kVar.f10896a;
        }
        return null;
    }

    @Override // c6.g
    public long open(k kVar) throws IOException {
        s(kVar);
        this.f10876e = kVar;
        Uri uriNormalizeScheme = kVar.f10896a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        com.google.common.base.p.l("data".equals(scheme), "Unsupported scheme: %s", scheme);
        String[] strArrV1 = t0.v1(uriNormalizeScheme.getSchemeSpecificPart(), ",");
        if (strArrV1.length != 2) {
            throw x5.w.b("Unexpected URI format: " + uriNormalizeScheme, null);
        }
        String str = strArrV1[1];
        if (strArrV1[0].contains(";base64")) {
            try {
                this.f10877f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e7) {
                throw x5.w.b("Error while parsing Base64 encoded string: " + str, e7);
            }
        } else {
            this.f10877f = t0.x0(URLDecoder.decode(str, StandardCharsets.US_ASCII.name()));
        }
        long j6 = kVar.f10902g;
        byte[] bArr = this.f10877f;
        if (j6 > bArr.length) {
            this.f10877f = null;
            throw new h(2008);
        }
        int i6 = (int) j6;
        this.f10878g = i6;
        int length = bArr.length - i6;
        this.f10879h = length;
        long j7 = kVar.f10903h;
        if (j7 != -1) {
            this.f10879h = (int) Math.min(length, j7);
        }
        t(kVar);
        long j8 = kVar.f10903h;
        return j8 != -1 ? j8 : this.f10879h;
    }

    @Override // x5.h
    public int read(byte[] bArr, int i6, int i7) {
        if (i7 == 0) {
            return 0;
        }
        int i8 = this.f10879h;
        if (i8 == 0) {
            return -1;
        }
        int iMin = Math.min(i7, i8);
        System.arraycopy(t0.i(this.f10877f), this.f10878g, bArr, i6, iMin);
        this.f10878g += iMin;
        this.f10879h -= iMin;
        q(iMin);
        return iMin;
    }
}
