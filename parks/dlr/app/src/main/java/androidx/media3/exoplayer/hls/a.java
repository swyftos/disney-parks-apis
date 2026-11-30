package androidx.media3.exoplayer.hls;

import android.net.Uri;
import com.google.common.base.s;
import j6.x;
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

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class a implements j6.f {
    private final j6.f a;
    private final byte[] b;
    private final byte[] c;
    private CipherInputStream d;

    public a(j6.f fVar, byte[] bArr, byte[] bArr2) {
        this.a = fVar;
        this.b = bArr;
        this.c = bArr2;
    }

    @Override // j6.f
    public final void a(x xVar) {
        s.s(xVar);
        this.a.a(xVar);
    }

    @Override // j6.f
    public final long b(j6.j jVar) throws IOException {
        try {
            Cipher cipherD = d();
            try {
                cipherD.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(this.c));
                j6.h hVar = new j6.h(this.a, jVar);
                this.d = new CipherInputStream(hVar, cipherD);
                hVar.open();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                throw new RuntimeException(e);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // j6.f
    public void close() throws IOException {
        if (this.d != null) {
            this.d = null;
            this.a.close();
        }
    }

    protected Cipher d() throws NoSuchPaddingException, NoSuchAlgorithmException {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    @Override // j6.f
    public final Map<String, List<String>> getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // j6.f
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // e6.h
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        s.s(this.d);
        int i3 = this.d.read(bArr, i, i2);
        if (i3 < 0) {
            return -1;
        }
        return i3;
    }
}
