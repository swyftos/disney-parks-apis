package org.chromium.net;

import internal.org.jni_zero.CalledByNative;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class AndroidCertVerifyResult {
    private final int a;
    private final boolean b;
    private final List<X509Certificate> c;

    public AndroidCertVerifyResult(int i, boolean z, List<X509Certificate> list) {
        this.a = i;
        this.b = z;
        this.c = new ArrayList(list);
    }

    @CalledByNative
    public byte[][] getCertificateChainEncoded() {
        byte[][] bArr = new byte[this.c.size()][];
        for (int i = 0; i < this.c.size(); i++) {
            try {
                bArr[i] = this.c.get(i).getEncoded();
            } catch (CertificateEncodingException unused) {
                return new byte[0][];
            }
        }
        return bArr;
    }

    @CalledByNative
    public int getStatus() {
        return this.a;
    }

    @CalledByNative
    public boolean isIssuedByKnownRoot() {
        return this.b;
    }

    public AndroidCertVerifyResult(int i) {
        this.a = i;
        this.b = false;
        this.c = Collections.EMPTY_LIST;
    }
}
