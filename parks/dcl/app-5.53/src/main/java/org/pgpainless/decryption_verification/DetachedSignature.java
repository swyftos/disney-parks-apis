package org.pgpainless.decryption_verification;

import org.bouncycastle.openpgp.PGPSignature;
import org.pgpainless.key.OpenPgpV4Fingerprint;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DetachedSignature {
    private final OpenPgpV4Fingerprint fingerprint;
    private final PGPSignature signature;
    private boolean verified;

    public DetachedSignature(PGPSignature pGPSignature, OpenPgpV4Fingerprint openPgpV4Fingerprint) {
        this.signature = pGPSignature;
        this.fingerprint = openPgpV4Fingerprint;
    }

    public void setVerified(boolean z) {
        this.verified = z;
    }

    public PGPSignature getSignature() {
        return this.signature;
    }

    public OpenPgpV4Fingerprint getFingerprint() {
        return this.fingerprint;
    }
}
