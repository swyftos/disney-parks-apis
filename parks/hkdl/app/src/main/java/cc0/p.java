package cc0;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
abstract class p implements ob0.w {
    p() {
    }

    @Override // ob0.w
    public OutputStream a(OutputStream outputStream, byte[] bArr) throws GeneralSecurityException, IOException {
        return new x(this, outputStream, bArr);
    }

    @Override // ob0.w
    public InputStream b(InputStream inputStream, byte[] bArr) throws GeneralSecurityException, IOException {
        return new w(this, inputStream, bArr);
    }

    public abstract int c();

    public abstract int d();

    public abstract int e();

    public abstract int f();

    public abstract u g() throws GeneralSecurityException;

    public abstract v h(byte[] bArr) throws GeneralSecurityException;
}
