package com.google.crypto.tink.keyderivation;

import com.google.crypto.tink.Key;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
public abstract class KeyDerivationKey extends Key {
    @Override // com.google.crypto.tink.Key
    public abstract KeyDerivationParameters getParameters();
}
