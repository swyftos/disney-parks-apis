package p000;

import java.io.ByteArrayInputStream;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰΰααΰα, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0134 extends ByteArrayInputStream {
    public C0134(byte[] bArr) {
        super(bArr);
    }

    public C0169 readObject() {
        int i = read();
        if (i <= 0) {
            return null;
        }
        int i2 = read();
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        if (read(bArr, 0, i3) < i3) {
            return null;
        }
        return new C0169((byte) i2, bArr);
    }
}
