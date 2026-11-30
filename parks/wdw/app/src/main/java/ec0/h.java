package ec0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes34.dex */
public final class h implements dc0.g {
    private static final com.google.crypto.tink.config.internal.b.EnumC0030b b = com.google.crypto.tink.config.internal.b.EnumC0030b.ALGORITHM_REQUIRES_BORINGCRYPTO;
    private final dc0.i a;

    public h(dc0.i iVar) throws GeneralSecurityException {
        if (!b.isCompatible()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.a = iVar;
    }
}
