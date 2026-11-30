package io.jsonwebtoken.impl.crypto;

import io.jsonwebtoken.security.SignatureException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface Signer {
    byte[] sign(byte[] bArr) throws SignatureException;
}
