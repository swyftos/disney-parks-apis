package wa0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class g implements va0.g {
    private static final com.google.crypto.tink.config.internal.b.EnumC0025b b = com.google.crypto.tink.config.internal.b.EnumC0025b.ALGORITHM_NOT_FIPS;
    private final va0.a a;

    public g(va0.a aVar) throws GeneralSecurityException {
        if (!b.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        this.a = aVar;
    }
}
