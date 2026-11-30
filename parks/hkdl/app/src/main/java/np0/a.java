package np0;

import dq0.e;
import java.io.ByteArrayOutputStream;
import java.security.MessageDigest;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class a {
    private static final dq0.c c = e.l(a.class);
    private int a;
    private MessageDigest b;

    public a(String str, String str2) {
        this.b = vp0.c.a(str, str2);
        b();
    }

    private void b() {
        this.a = vp0.a.a(this.b.getDigestLength());
        if (e()) {
            c.b("Hash Algorithm: {} with hashlen: {} bits", this.b.getAlgorithm(), Integer.valueOf(this.a));
        }
    }

    private boolean e() {
        return false;
    }

    long a(int i) {
        return (int) Math.ceil(i / this.a);
    }

    public byte[] c(byte[] bArr, int i, byte[] bArr2) {
        long jA = a(i);
        if (e()) {
            dq0.c cVar = c;
            cVar.v("reps: {}", String.valueOf(jA));
            cVar.v("otherInfo: {}", vp0.a.o(bArr2));
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i2 = 1; i2 <= jA; i2++) {
            byte[] bArrF = vp0.a.f(i2);
            if (e()) {
                dq0.c cVar2 = c;
                cVar2.v("rep {} hashing ", Integer.valueOf(i2));
                cVar2.v(" counter: {}", vp0.a.o(bArrF));
                cVar2.v(" z: {}", vp0.a.o(bArr));
                cVar2.v(" otherInfo: {}", vp0.a.o(bArr2));
            }
            this.b.update(bArrF);
            this.b.update(bArr);
            this.b.update(bArr2);
            byte[] bArrDigest = this.b.digest();
            if (e()) {
                c.b(" k({}): {}", Integer.valueOf(i2), vp0.a.o(bArrDigest));
            }
            byteArrayOutputStream.write(bArrDigest, 0, bArrDigest.length);
        }
        int iC = vp0.a.c(i);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (e()) {
            c.v("derived key material: {}", vp0.a.o(byteArray));
        }
        if (byteArray.length != iC) {
            byteArray = vp0.a.n(byteArray, 0, iC);
            if (e()) {
                c.b("first {} bits of derived key material: {}", Integer.valueOf(i), vp0.a.o(byteArray));
            }
        }
        if (e()) {
            c.v("final derived key material: {}", vp0.a.o(byteArray));
        }
        return byteArray;
    }

    public byte[] d(byte[] bArr, int i, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
        if (e()) {
            c.p("KDF:\n  z: " + vp0.a.o(bArr) + "\n  keydatalen: " + i + "  algorithmId: " + vp0.a.o(bArr2) + "\n  partyUInfo: " + vp0.a.o(bArr3) + "\n  partyVInfo: " + vp0.a.o(bArr4) + "\n  suppPubInfo: " + vp0.a.o(bArr5) + "\n  suppPrivInfo: " + vp0.a.o(bArr6));
        }
        return c(bArr, i, vp0.a.d(bArr2, bArr3, bArr4, bArr5, bArr6));
    }
}
