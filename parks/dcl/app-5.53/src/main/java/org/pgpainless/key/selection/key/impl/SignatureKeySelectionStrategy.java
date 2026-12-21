package org.pgpainless.key.selection.key.impl;

import org.bouncycastle.openpgp.PGPSecretKey;
import org.pgpainless.key.selection.key.SecretKeySelectionStrategy;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class SignatureKeySelectionStrategy<O> extends SecretKeySelectionStrategy<O> {
    @Override // org.pgpainless.key.selection.key.KeySelectionStrategy
    public boolean accept(O o, PGPSecretKey pGPSecretKey) {
        return pGPSecretKey.isSigningKey();
    }
}
