package ec0;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes34.dex */
public final class g implements dc0.g {
    private static final com.google.crypto.tink.config.internal.b.EnumC0030b b = com.google.crypto.tink.config.internal.b.EnumC0030b.ALGORITHM_NOT_FIPS;
    private final dc0.a a;

    public g(dc0.a aVar) throws GeneralSecurityException {
        if (!b.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        this.a = aVar;
    }
}
