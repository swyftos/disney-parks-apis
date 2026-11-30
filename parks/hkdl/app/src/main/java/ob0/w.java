package ob0;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public interface w {
    OutputStream a(OutputStream outputStream, byte[] bArr) throws GeneralSecurityException, IOException;

    InputStream b(InputStream inputStream, byte[] bArr) throws GeneralSecurityException, IOException;
}
