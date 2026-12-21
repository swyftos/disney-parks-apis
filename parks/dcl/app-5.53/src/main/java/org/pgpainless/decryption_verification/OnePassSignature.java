package org.pgpainless.decryption_verification;

import org.bouncycastle.openpgp.PGPException;
import org.bouncycastle.openpgp.PGPOnePassSignature;
import org.bouncycastle.openpgp.PGPSignature;
import org.pgpainless.key.OpenPgpV4Fingerprint;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class OnePassSignature {
    private final OpenPgpV4Fingerprint fingerprint;
    private final PGPOnePassSignature onePassSignature;
    private PGPSignature signature;
    private boolean verified;

    public OnePassSignature(PGPOnePassSignature pGPOnePassSignature, OpenPgpV4Fingerprint openPgpV4Fingerprint) {
        this.onePassSignature = pGPOnePassSignature;
        this.fingerprint = openPgpV4Fingerprint;
    }

    public PGPOnePassSignature getOnePassSignature() {
        return this.onePassSignature;
    }

    public boolean verify(PGPSignature pGPSignature) throws PGPException {
        boolean zVerify = getOnePassSignature().verify(pGPSignature);
        this.verified = zVerify;
        if (zVerify) {
            this.signature = pGPSignature;
        }
        return zVerify;
    }

    public PGPSignature getSignature() {
        return this.signature;
    }
}
