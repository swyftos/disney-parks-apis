package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Key;
import java.util.Optional;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
public abstract class JwtSignaturePublicKey extends Key {
    public abstract Optional<String> getKid();

    @Override // com.google.crypto.tink.Key
    public abstract JwtSignatureParameters getParameters();
}
