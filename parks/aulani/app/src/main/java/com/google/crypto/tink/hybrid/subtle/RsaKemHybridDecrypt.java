package com.google.crypto.tink.hybrid.subtle;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.HybridDecrypt;
import com.google.crypto.tink.aead.subtle.AeadFactory;
import com.google.crypto.tink.subtle.Hkdf;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.interfaces.RSAKey;
import java.security.interfaces.RSAPrivateKey;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
public final class RsaKemHybridDecrypt implements HybridDecrypt {
    private final AeadFactory aeadFactory;
    private final String hkdfHmacAlgo;
    private final byte[] hkdfSalt;
    private final int modSizeInBytes;
    private final PrivateKey recipientPrivateKey;

    private RsaKemHybridDecrypt(final PrivateKey recipientPrivateKey, String hkdfHmacAlgo, final byte[] hkdfSalt, AeadFactory aeadFactory) throws GeneralSecurityException {
        BigInteger modulus = ((RSAKey) recipientPrivateKey).getModulus();
        RsaKem.validateRsaModulus(modulus);
        this.recipientPrivateKey = recipientPrivateKey;
        this.hkdfSalt = hkdfSalt;
        this.hkdfHmacAlgo = hkdfHmacAlgo;
        this.aeadFactory = aeadFactory;
        this.modSizeInBytes = RsaKem.bigIntSizeInBytes(modulus);
    }

    public RsaKemHybridDecrypt(final RSAPrivateKey recipientPrivateKey, String hkdfHmacAlgo, final byte[] hkdfSalt, AeadFactory aeadFactory) throws GeneralSecurityException {
        this((PrivateKey) recipientPrivateKey, hkdfHmacAlgo, hkdfSalt, aeadFactory);
    }

    public static RsaKemHybridDecrypt create(final PrivateKey recipientPrivateKey, String hkdfHmacAlgo, final byte[] hkdfSalt, AeadFactory aeadFactory) throws GeneralSecurityException {
        if (!(recipientPrivateKey instanceof RSAKey)) {
            throw new InvalidKeyException("Must be an RSA private key");
        }
        return new RsaKemHybridDecrypt(recipientPrivateKey, hkdfHmacAlgo, hkdfSalt, aeadFactory);
    }

    @Override // com.google.crypto.tink.HybridDecrypt
    public byte[] decrypt(final byte[] ciphertext, final byte[] contextInfo) throws GeneralSecurityException {
        if (ciphertext.length < this.modSizeInBytes) {
            throw new GeneralSecurityException(String.format("Ciphertext must be of at least size %d bytes, but got %d", Integer.valueOf(this.modSizeInBytes), Integer.valueOf(ciphertext.length)));
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(ciphertext);
        byte[] bArr = new byte[this.modSizeInBytes];
        byteBufferWrap.get(bArr);
        Aead aeadCreateAead = this.aeadFactory.createAead(Hkdf.computeHkdf(this.hkdfHmacAlgo, RsaKem.rsaDecrypt(this.recipientPrivateKey, bArr), this.hkdfSalt, contextInfo, this.aeadFactory.getKeySizeInBytes()));
        byte[] bArr2 = new byte[byteBufferWrap.remaining()];
        byteBufferWrap.get(bArr2);
        return aeadCreateAead.decrypt(bArr2, RsaKem.EMPTY_AAD);
    }
}
