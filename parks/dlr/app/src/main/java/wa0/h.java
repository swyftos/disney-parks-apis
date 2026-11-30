package wa0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class h implements va0.g {
    private static final com.google.crypto.tink.config.internal.b.EnumC0025b b = com.google.crypto.tink.config.internal.b.EnumC0025b.ALGORITHM_REQUIRES_BORINGCRYPTO;
    private final va0.i a;

    public h(va0.i iVar) throws GeneralSecurityException {
        if (!b.isCompatible()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.a = iVar;
    }
}
