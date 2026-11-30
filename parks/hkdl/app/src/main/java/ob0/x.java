package ob0;

import com.google.crypto.tink.internal.g0;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class x {
    public static t a(byte[] bArr) throws GeneralSecurityException {
        try {
            return com.google.crypto.tink.internal.w.c().i(g0.b(zb0.g0.a0(bArr, com.google.crypto.tink.shaded.protobuf.p.b())));
        } catch (IOException e) {
            throw new GeneralSecurityException("Failed to parse proto", e);
        }
    }

    public static byte[] b(t tVar) throws GeneralSecurityException {
        return tVar instanceof com.google.crypto.tink.internal.k ? ((com.google.crypto.tink.internal.k) tVar).b().d().h() : ((g0) com.google.crypto.tink.internal.w.c().o(tVar, g0.class)).d().h();
    }
}
