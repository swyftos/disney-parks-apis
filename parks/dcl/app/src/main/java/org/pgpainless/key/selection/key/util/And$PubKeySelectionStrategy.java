package org.pgpainless.key.selection.key.util;

import org.bouncycastle.openpgp.PGPPublicKey;
import org.pgpainless.key.selection.key.PublicKeySelectionStrategy;

/* JADX INFO: loaded from: classes3.dex */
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
