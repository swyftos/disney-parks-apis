package xb0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class h implements wb0.g {
    private static final com.google.crypto.tink.config.internal.b.EnumC0027b b = com.google.crypto.tink.config.internal.b.EnumC0027b.ALGORITHM_REQUIRES_BORINGCRYPTO;
    private final wb0.i a;

    public h(wb0.i iVar) throws GeneralSecurityException {
        if (!b.isCompatible()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.a = iVar;
    }
}
