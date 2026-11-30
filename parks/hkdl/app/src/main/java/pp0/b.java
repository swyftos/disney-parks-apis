package pp0;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.security.interfaces.ECKey;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class b extends pp0.a implements e {
    private String h;
    private int i;

    public static class a extends b {
        public a() {
            super("ES256", "SHA256withECDSA", "P-256", 64);
        }
    }

    /* JADX INFO: renamed from: pp0.b$b, reason: collision with other inner class name */
    public static class C0093b extends b {
        public C0093b() {
            super("ES384", "SHA384withECDSA", "P-384", 96);
        }
    }

    public static class c extends b {
        public c() {
            super("ES512", "SHA512withECDSA", "P-521", 132);
        }
    }

    public b(String str, String str2, String str3, int i) {
        super(str, str2, "EC");
        this.h = str3;
        this.i = i;
    }

    public static byte[] t(byte[] bArr) throws IOException {
        byte[] bArr2;
        int length = bArr.length / 2;
        int i = length;
        while (i > 0 && bArr[length - i] == 0) {
            i--;
        }
        int i2 = length - i;
        int i3 = bArr[i2] < 0 ? i + 1 : i;
        int i4 = length;
        while (i4 > 0 && bArr[(length * 2) - i4] == 0) {
            i4--;
        }
        int i5 = (length * 2) - i4;
        int i6 = bArr[i5] < 0 ? i4 + 1 : i4;
        int i7 = i3 + 4 + i6;
        if (i7 > 255) {
            throw new IOException("Invalid format of ECDSA signature");
        }
        int i8 = 1;
        if (i7 < 128) {
            bArr2 = new byte[i3 + 6 + i6];
        } else {
            bArr2 = new byte[i3 + 7 + i6];
            bArr2[1] = -127;
            i8 = 2;
        }
        bArr2[0] = 48;
        bArr2[i8] = (byte) i7;
        bArr2[i8 + 1] = 2;
        bArr2[i8 + 2] = (byte) i3;
        int i9 = i8 + 3 + i3;
        System.arraycopy(bArr, i2, bArr2, i9 - i, i);
        bArr2[i9] = 2;
        bArr2[i9 + 1] = (byte) i6;
        System.arraycopy(bArr, i5, bArr2, ((i9 + 2) + i6) - i4, i4);
        return bArr2;
    }

    private void v(Key key) throws vp0.f {
        if (key instanceof ECKey) {
            String strB = tp0.d.b(((ECKey) key).getParams().getCurve());
            if (u().equals(strB)) {
                return;
            }
            throw new vp0.f(f() + Constants.SEPARATOR + i() + " expects a key using " + u() + " but was " + strB);
        }
    }

    @Override // pp0.a, pp0.e
    public boolean h(byte[] bArr, Key key, byte[] bArr2, hp0.a aVar) throws vp0.g {
        try {
            return super.h(t(bArr), key, bArr2, aVar);
        } catch (IOException e) {
            throw new vp0.g("Unable to convert R and S as a concatenated byte array to DER encoding.", e);
        }
    }

    @Override // pp0.a
    public void s(PublicKey publicKey) throws vp0.f {
        v(publicKey);
    }

    public String u() {
        return this.h;
    }
}
