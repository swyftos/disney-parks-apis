package hc0;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.GeneralSecurityException;
import java.util.List;

/* JADX INFO: loaded from: classes35.dex */
final class v implements vb0.w {
    private final List<vb0.w> a;
    private final vb0.w b;

    public v(List<vb0.w> list, vb0.w wVar) throws GeneralSecurityException {
        this.a = list;
        this.b = wVar;
    }

    public OutputStream a(OutputStream outputStream, byte[] bArr) throws GeneralSecurityException, IOException {
        return this.b.a(outputStream, bArr);
    }

    public InputStream b(InputStream inputStream, byte[] bArr) throws GeneralSecurityException, IOException {
        return new k(this.a, inputStream, bArr);
    }
}
