package jc0;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes35.dex */
abstract class p implements vb0.w {
    p() {
    }

    public OutputStream a(OutputStream outputStream, byte[] bArr) throws GeneralSecurityException, IOException {
        return new x(this, outputStream, bArr);
    }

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
