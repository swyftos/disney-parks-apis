package wp0;

import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class a extends SecretKeySpec {
    public a(byte[] bArr) {
        super(bArr, "AES");
    }

    public String toString() {
        return yp0.a.a(getEncoded().length) + " bit AES key";
    }
}
