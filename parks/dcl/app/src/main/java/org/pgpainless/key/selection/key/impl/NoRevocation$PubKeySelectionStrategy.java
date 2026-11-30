package org.pgpainless.key.selection.key.impl;

import org.bouncycastle.openpgp.PGPPublicKey;
import org.pgpainless.key.selection.key.PublicKeySelectionStrategy;

/* JADX INFO: loaded from: classes3.dex */
public class NoRevocation$PubKeySelectionStrategy<O> extends PublicKeySelectionStrategy<O> {
    @Override // org.pgpainless.key.selection.key.KeySelectionStrategy
    public boolean accept(O o, PGPPublicKey pGPPublicKey) {
        return !pGPPublicKey.hasRevocation();
    }
}
