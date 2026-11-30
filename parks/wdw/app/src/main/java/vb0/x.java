package vb0;

import com.google.crypto.tink.internal.g0;
import com.google.crypto.tink.shaded.protobuf.b0;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes34.dex */
public final class x {
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.crypto.tink.shaded.protobuf.b0 */
    public static t a(byte[] bArr) throws GeneralSecurityException, b0 {
        try {
            return com.google.crypto.tink.internal.w.c().i(g0.b(gc0.g0.Z(bArr, com.google.crypto.tink.shaded.protobuf.p.b())));
        } catch (IOException e) {
            throw new GeneralSecurityException("Failed to parse proto", e);
        }
    }

    public static byte[] b(t tVar) throws GeneralSecurityException {
        return tVar instanceof com.google.crypto.tink.internal.k ? ((com.google.crypto.tink.internal.k) tVar).b().d().g() : ((g0) com.google.crypto.tink.internal.w.c().o(tVar, g0.class)).d().g();
    }
}
