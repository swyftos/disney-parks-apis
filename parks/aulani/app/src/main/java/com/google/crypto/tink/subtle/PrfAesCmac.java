package com.google.crypto.tink.subtle;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.prf.AesCmacPrfKey;
import com.google.crypto.tink.prf.AesCmacPrfParameters;
import com.google.crypto.tink.prf.Prf;
import com.google.crypto.tink.prf.internal.PrfAesCmacConscrypt;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
@Immutable
public final class PrfAesCmac implements Prf {
    private final Prf prf;

    private static AesCmacPrfKey createAesCmacPrfKey(byte[] key) throws GeneralSecurityException {
        return AesCmacPrfKey.create(AesCmacPrfParameters.create(key.length), SecretBytes.copyFrom(key, InsecureSecretKeyAccess.get()));
    }

    private PrfAesCmac(AesCmacPrfKey key) throws GeneralSecurityException {
        this.prf = create(key);
    }

    public PrfAesCmac(final byte[] key) throws GeneralSecurityException {
        this(createAesCmacPrfKey(key));
    }

    @Immutable
    private static class PrfImplementation implements Prf {
        private static final int SMALL_DATA_SIZE = 64;
        final Prf large;
        final Prf small;

        @Override // com.google.crypto.tink.prf.Prf
        public byte[] compute(final byte[] data, int outputLength) throws GeneralSecurityException {
            if (data.length <= 64) {
                return this.small.compute(data, outputLength);
            }
            return this.large.compute(data, outputLength);
        }

        private PrfImplementation(Prf small, Prf large) {
            this.small = small;
            this.large = large;
        }
    }

    public static Prf create(AesCmacPrfKey key) throws GeneralSecurityException {
        Prf prfCreate = com.google.crypto.tink.prf.internal.PrfAesCmac.create(key);
        try {
            return new PrfImplementation(prfCreate, PrfAesCmacConscrypt.create(key));
        } catch (GeneralSecurityException unused) {
            return prfCreate;
        }
    }

    @Override // com.google.crypto.tink.prf.Prf
    public byte[] compute(final byte[] data, int outputLength) throws GeneralSecurityException {
        return this.prf.compute(data, outputLength);
    }
}
