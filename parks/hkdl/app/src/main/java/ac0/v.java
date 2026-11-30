package ac0;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.GeneralSecurityException;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class v implements ob0.w {
    private final List<ob0.w> a;
    private final ob0.w b;

    public v(List<ob0.w> list, ob0.w wVar) throws GeneralSecurityException {
        this.a = list;
        this.b = wVar;
    }

    @Override // ob0.w
    public OutputStream a(OutputStream outputStream, byte[] bArr) throws GeneralSecurityException, IOException {
        return this.b.a(outputStream, bArr);
    }

    @Override // ob0.w
    public InputStream b(InputStream inputStream, byte[] bArr) throws GeneralSecurityException, IOException {
        return new k(this.a, inputStream, bArr);
    }
}
