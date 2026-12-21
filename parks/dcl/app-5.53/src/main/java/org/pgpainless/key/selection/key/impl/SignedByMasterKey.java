package org.pgpainless.key.selection.key.impl;

import java.util.Arrays;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.bouncycastle.openpgp.PGPException;
import org.bouncycastle.openpgp.PGPPublicKey;
import org.bouncycastle.openpgp.PGPSignature;
import org.bouncycastle.openpgp.operator.bc.BcPGPContentVerifierBuilderProvider;
import org.pgpainless.key.selection.key.PublicKeySelectionStrategy;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class SignedByMasterKey {
    private static final Logger LOGGER = Logger.getLogger(SignedByMasterKey.class.getName());

    public static class PubkeySelectionStrategy extends PublicKeySelectionStrategy<PGPPublicKey> {
        @Override // org.pgpainless.key.selection.key.KeySelectionStrategy
        public boolean accept(PGPPublicKey pGPPublicKey, PGPPublicKey pGPPublicKey2) {
            if (Arrays.equals(pGPPublicKey.getFingerprint(), pGPPublicKey2.getFingerprint())) {
                return true;
            }
            Iterator signaturesForKeyID = pGPPublicKey2.getSignaturesForKeyID(pGPPublicKey.getKeyID());
            while (signaturesForKeyID.hasNext()) {
                PGPSignature pGPSignature = (PGPSignature) signaturesForKeyID.next();
                if (pGPSignature.getSignatureType() == 24) {
                    try {
                        pGPSignature.init(new BcPGPContentVerifierBuilderProvider(), pGPPublicKey);
                        return pGPSignature.verifyCertification(pGPPublicKey, pGPPublicKey2);
                    } catch (PGPException unused) {
                        SignedByMasterKey.LOGGER.log(Level.WARNING, "Could not verify subkey signature of key " + Long.toHexString(pGPPublicKey.getKeyID()) + " on key " + Long.toHexString(pGPPublicKey2.getKeyID()));
                    }
                }
            }
            return false;
        }
    }
}
