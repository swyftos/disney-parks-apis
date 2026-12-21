package org.pgpainless.key.selection.key.util;

import org.bouncycastle.openpgp.PGPPublicKey;
import org.pgpainless.key.selection.key.PublicKeySelectionStrategy;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class And$PubKeySelectionStrategy<O> extends PublicKeySelectionStrategy<O> {
    private final PublicKeySelectionStrategy<O> left;
    private final PublicKeySelectionStrategy<O> right;

    public And$PubKeySelectionStrategy(PublicKeySelectionStrategy<O> publicKeySelectionStrategy, PublicKeySelectionStrategy<O> publicKeySelectionStrategy2) {
        this.left = publicKeySelectionStrategy;
        this.right = publicKeySelectionStrategy2;
    }

    @Override // org.pgpainless.key.selection.key.KeySelectionStrategy
    public boolean accept(O o, PGPPublicKey pGPPublicKey) {
        return this.left.accept(o, pGPPublicKey) && this.right.accept(o, pGPPublicKey);
    }
}
