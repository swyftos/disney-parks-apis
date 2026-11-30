package gr0;

import java.io.ByteArrayOutputStream;
import java.security.MessageDigest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private static final Logger c = LoggerFactory.getLogger((Class<?>) a.class);
    private int a;
    private MessageDigest b;

    public a(String str, String str2) {
        this.b = or0.c.a(str, str2);
        b();
    }

    private void b() {
        this.a = or0.a.a(this.b.getDigestLength());
        if (e()) {
            c.trace("Hash Algorithm: {} with hashlen: {} bits", this.b.getAlgorithm(), Integer.valueOf(this.a));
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
            Logger logger = c;
            logger.trace("reps: {}", String.valueOf(jA));
            logger.trace("otherInfo: {}", or0.a.o(bArr2));
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i2 = 1; i2 <= jA; i2++) {
            byte[] bArrF = or0.a.f(i2);
            if (e()) {
                Logger logger2 = c;
                logger2.trace("rep {} hashing ", Integer.valueOf(i2));
                logger2.trace(" counter: {}", or0.a.o(bArrF));
                logger2.trace(" z: {}", or0.a.o(bArr));
                logger2.trace(" otherInfo: {}", or0.a.o(bArr2));
            }
            this.b.update(bArrF);
            this.b.update(bArr);
            this.b.update(bArr2);
            byte[] bArrDigest = this.b.digest();
            if (e()) {
                c.trace(" k({}): {}", Integer.valueOf(i2), or0.a.o(bArrDigest));
            }
            byteArrayOutputStream.write(bArrDigest, 0, bArrDigest.length);
        }
        int iC = or0.a.c(i);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (e()) {
            c.trace("derived key material: {}", or0.a.o(byteArray));
        }
        if (byteArray.length != iC) {
            byteArray = or0.a.n(byteArray, 0, iC);
            if (e()) {
                c.trace("first {} bits of derived key material: {}", Integer.valueOf(i), or0.a.o(byteArray));
            }
        }
        if (e()) {
            c.trace("final derived key material: {}", or0.a.o(byteArray));
        }
        return byteArray;
    }

    public byte[] d(byte[] bArr, int i, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
        if (e()) {
            c.trace("KDF:\n  z: " + or0.a.o(bArr) + "\n  keydatalen: " + i + "  algorithmId: " + or0.a.o(bArr2) + "\n  partyUInfo: " + or0.a.o(bArr3) + "\n  partyVInfo: " + or0.a.o(bArr4) + "\n  suppPubInfo: " + or0.a.o(bArr5) + "\n  suppPrivInfo: " + or0.a.o(bArr6));
        }
        return c(bArr, i, or0.a.d(bArr2, bArr3, bArr4, bArr5, bArr6));
    }
}
