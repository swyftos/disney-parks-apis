package pp0;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.GCMParameterSpec;
import org.slf4j.Logger;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class s {
    private String a;
    private int b;

    public static class a {
        private byte[] a;
        private byte[] b;
    }

    public s(String str, int i) {
        this.a = str;
        this.b = i;
    }

    private Cipher c(Key key, byte[] bArr, int i, String str) throws yp0.g {
        Cipher cipherA = f.a(this.a, str);
        try {
            cipherA.init(i, key, new GCMParameterSpec(yp0.a.a(this.b), bArr));
            return cipherA;
        } catch (InvalidAlgorithmParameterException e) {
            throw new yp0.g(e.toString(), e);
        } catch (InvalidKeyException e2) {
            throw new yp0.g("Invalid key for " + this.a, e2);
        }
    }

    private void e(Cipher cipher, byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        cipher.updateAAD(bArr);
    }

    public byte[] a(Key key, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, String str) throws yp0.g {
        Cipher cipherC = c(key, bArr, 2, str);
        e(cipherC, bArr4);
        try {
            return cipherC.doFinal(yp0.a.d(bArr2, bArr3));
        } catch (BadPaddingException | IllegalBlockSizeException e) {
            throw new yp0.g(e.toString(), e);
        }
    }

    public a b(Key key, byte[] bArr, byte[] bArr2, byte[] bArr3, String str) throws yp0.g {
        Cipher cipherC = c(key, bArr, 1, str);
        e(cipherC, bArr3);
        try {
            byte[] bArrDoFinal = cipherC.doFinal(bArr2);
            a aVar = new a();
            int length = bArrDoFinal.length - this.b;
            aVar.a = yp0.a.n(bArrDoFinal, 0, length);
            aVar.b = yp0.a.n(bArrDoFinal, length, this.b);
            return aVar;
        } catch (BadPaddingException | IllegalBlockSizeException e) {
            throw new yp0.g(e.toString(), e);
        }
    }

    public boolean d(Logger logger, int i, int i2, String str) {
        if (!e.a(this.a, i)) {
            return false;
        }
        try {
            b(new wp0.a(new byte[i]), new byte[i2], new byte[]{112, 108, 97, 105, 110, 116, 101, 120, 116}, new byte[]{97, 97, 100}, null);
            return true;
        } catch (Throwable th) {
            logger.debug("{} is not available ({}).", str, yp0.b.a(th));
            return false;
        }
    }
}
