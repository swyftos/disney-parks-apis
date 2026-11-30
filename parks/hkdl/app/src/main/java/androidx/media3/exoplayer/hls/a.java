package androidx.media3.exoplayer.hls;

import android.net.Uri;
import apptentive.com.android.encryption.KeyResolver23;
import c6.d0;
import com.google.common.base.p;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class a implements c6.g {
    private final c6.g a;
    private final byte[] b;
    private final byte[] c;
    private CipherInputStream d;

    public a(c6.g gVar, byte[] bArr, byte[] bArr2) {
        this.a = gVar;
        this.b = bArr;
        this.c = bArr2;
    }

    public final void addTransferListener(d0 d0Var) {
        p.s(d0Var);
        this.a.addTransferListener(d0Var);
    }

    public void close() throws IOException {
        if (this.d != null) {
            this.d = null;
            this.a.close();
        }
    }

    public final Map<String, List<String>> getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    public final Uri getUri() {
        return this.a.getUri();
    }

    protected Cipher k() throws NoSuchPaddingException, NoSuchAlgorithmException {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    public final long open(c6.k kVar) throws IOException {
        try {
            Cipher cipherK = k();
            try {
                cipherK.init(2, new SecretKeySpec(this.b, KeyResolver23.ALGORITHM), new IvParameterSpec(this.c));
                c6.i iVar = new c6.i(this.a, kVar);
                this.d = new CipherInputStream(iVar, cipherK);
                iVar.b();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                throw new RuntimeException(e);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            throw new RuntimeException(e2);
        }
    }

    public final int read(byte[] bArr, int i, int i2) throws IOException {
        p.s(this.d);
        int i3 = this.d.read(bArr, i, i2);
        if (i3 < 0) {
            return -1;
        }
        return i3;
    }
}
