package za0;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.GeneralSecurityException;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
final class v implements na0.w {
    private final List<na0.w> a;
    private final na0.w b;

    public v(List<na0.w> list, na0.w wVar) throws GeneralSecurityException {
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
