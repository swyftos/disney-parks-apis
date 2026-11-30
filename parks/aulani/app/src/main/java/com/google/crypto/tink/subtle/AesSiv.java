package com.google.crypto.tink.subtle;

import com.google.common.base.Ascii;
import com.google.crypto.tink.DeterministicAead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.daead.AesSivKey;
import com.google.crypto.tink.daead.subtle.DeterministicAeads;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.mac.internal.AesUtil;
import com.google.crypto.tink.prf.AesCmacPrfKey;
import com.google.crypto.tink.prf.AesCmacPrfParameters;
import com.google.crypto.tink.prf.Prf;
import com.google.crypto.tink.util.SecretBytes;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
public final class AesSiv implements DeterministicAead, DeterministicAeads {
    private static final int KEY_SIZE_IN_BYTES = 64;
    private static final int MAX_NUM_ASSOCIATED_DATA = 126;
    private final byte[] aesCtrKey;
    private final Prf cmacForS2V;
    private final byte[] outputPrefix;
    public static final TinkFipsUtil.AlgorithmFipsCompatibility FIPS = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    private static final byte[] blockZero = new byte[16];
    private static final byte[] blockOne = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};
    private static final ThreadLocal<Cipher> localAesCtrCipher = new ThreadLocal<Cipher>() { // from class: com.google.crypto.tink.subtle.AesSiv.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public Cipher initialValue() {
            try {
                return EngineFactory.CIPHER.getInstance("AES/CTR/NoPadding");
            } catch (GeneralSecurityException e) {
                throw new IllegalStateException(e);
            }
        }
    };

    public static DeterministicAeads create(AesSivKey key) throws GeneralSecurityException {
        return new AesSiv(validateKey(key.getKeyBytes().toByteArray(InsecureSecretKeyAccess.get())), key.getOutputPrefix());
    }

    private static Prf createCmac(byte[] key) throws GeneralSecurityException {
        return PrfAesCmac.create(AesCmacPrfKey.create(AesCmacPrfParameters.create(key.length), SecretBytes.copyFrom(key, InsecureSecretKeyAccess.get())));
    }

    private static byte[] validateKey(final byte[] key) throws GeneralSecurityException {
        if (key.length == 64) {
            return key;
        }
        throw new InvalidKeyException("invalid key size: " + key.length + " bytes; key must have 64 bytes");
    }

    AesSiv(final byte[] key, com.google.crypto.tink.util.Bytes outputPrefix) throws GeneralSecurityException {
        if (!FIPS.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
        }
        if (key.length != 32 && key.length != 64) {
            throw new InvalidKeyException("invalid key size: " + key.length + " bytes; key must have 32 or 64 bytes");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(key, 0, key.length / 2);
        this.aesCtrKey = Arrays.copyOfRange(key, key.length / 2, key.length);
        this.cmacForS2V = createCmac(bArrCopyOfRange);
        this.outputPrefix = outputPrefix.toByteArray();
    }

    public AesSiv(final byte[] key) throws GeneralSecurityException {
        this(validateKey(key), com.google.crypto.tink.util.Bytes.copyFrom(new byte[0]));
    }

    private byte[] s2v(final byte[]... s) throws GeneralSecurityException {
        byte[] bArrXor;
        if (s.length == 0) {
            return this.cmacForS2V.compute(blockOne, 16);
        }
        byte[] bArrCompute = this.cmacForS2V.compute(blockZero, 16);
        for (int i = 0; i < s.length - 1; i++) {
            byte[] bArr = s[i];
            if (bArr == null) {
                bArr = new byte[0];
            }
            bArrCompute = Bytes.xor(AesUtil.dbl(bArrCompute), this.cmacForS2V.compute(bArr, 16));
        }
        byte[] bArr2 = s[s.length - 1];
        if (bArr2.length >= 16) {
            bArrXor = Bytes.xorEnd(bArr2, bArrCompute);
        } else {
            bArrXor = Bytes.xor(AesUtil.cmacPad(bArr2), AesUtil.dbl(bArrCompute));
        }
        return this.cmacForS2V.compute(bArrXor, 16);
    }

    private void validateAssociatedDataLength(final int associatedDataLength) throws GeneralSecurityException {
        if (associatedDataLength > MAX_NUM_ASSOCIATED_DATA) {
            throw new GeneralSecurityException("Too many associated datas: " + associatedDataLength + " > 126");
        }
    }

    private byte[] encryptInternal(final byte[] plaintext, final byte[]... associatedDatas) throws GeneralSecurityException {
        validateAssociatedDataLength(associatedDatas.length);
        if (plaintext.length > 2147483631 - this.outputPrefix.length) {
            throw new GeneralSecurityException("plaintext too long");
        }
        Cipher cipher = localAesCtrCipher.get();
        byte[][] bArr = (byte[][]) Arrays.copyOf(associatedDatas, associatedDatas.length + 1);
        bArr[associatedDatas.length] = plaintext;
        byte[] bArrS2v = s2v(bArr);
        byte[] bArr2 = (byte[]) bArrS2v.clone();
        bArr2[8] = (byte) (bArr2[8] & Ascii.DEL);
        bArr2[12] = (byte) (bArr2[12] & Ascii.DEL);
        cipher.init(1, new SecretKeySpec(this.aesCtrKey, "AES"), new IvParameterSpec(bArr2));
        byte[] bArr3 = this.outputPrefix;
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + bArrS2v.length + plaintext.length);
        System.arraycopy(bArrS2v, 0, bArrCopyOf, this.outputPrefix.length, bArrS2v.length);
        if (cipher.doFinal(plaintext, 0, plaintext.length, bArrCopyOf, this.outputPrefix.length + bArrS2v.length) == plaintext.length) {
            return bArrCopyOf;
        }
        throw new GeneralSecurityException("not enough data written");
    }

    @Override // com.google.crypto.tink.daead.subtle.DeterministicAeads
    public byte[] encryptDeterministicallyWithAssociatedDatas(final byte[] plaintext, final byte[]... associatedDatas) throws GeneralSecurityException {
        return encryptInternal(plaintext, associatedDatas);
    }

    @Override // com.google.crypto.tink.DeterministicAead
    public byte[] encryptDeterministically(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        return encryptInternal(plaintext, associatedData);
    }

    private byte[] decryptInternal(final byte[] ciphertext, final byte[]... associatedDatas) throws GeneralSecurityException {
        validateAssociatedDataLength(associatedDatas.length);
        int length = ciphertext.length;
        byte[] bArr = this.outputPrefix;
        if (length < bArr.length + 16) {
            throw new GeneralSecurityException("Ciphertext too short.");
        }
        if (!Util.isPrefix(bArr, ciphertext)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        Cipher cipher = localAesCtrCipher.get();
        byte[] bArr2 = this.outputPrefix;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(ciphertext, bArr2.length, bArr2.length + 16);
        byte[] bArr3 = (byte[]) bArrCopyOfRange.clone();
        bArr3[8] = (byte) (bArr3[8] & Ascii.DEL);
        bArr3[12] = (byte) (bArr3[12] & Ascii.DEL);
        cipher.init(2, new SecretKeySpec(this.aesCtrKey, "AES"), new IvParameterSpec(bArr3));
        int length2 = this.outputPrefix.length + 16;
        int length3 = ciphertext.length - length2;
        byte[] bArrDoFinal = cipher.doFinal(ciphertext, length2, length3);
        if (length3 == 0 && bArrDoFinal == null && SubtleUtil.isAndroid()) {
            bArrDoFinal = new byte[0];
        }
        byte[][] bArr4 = (byte[][]) Arrays.copyOf(associatedDatas, associatedDatas.length + 1);
        bArr4[associatedDatas.length] = bArrDoFinal;
        if (Bytes.equal(bArrCopyOfRange, s2v(bArr4))) {
            return bArrDoFinal;
        }
        throw new AEADBadTagException("Integrity check failed.");
    }

    @Override // com.google.crypto.tink.daead.subtle.DeterministicAeads
    public byte[] decryptDeterministicallyWithAssociatedDatas(final byte[] ciphertext, final byte[]... associatedDatas) throws GeneralSecurityException {
        return decryptInternal(ciphertext, associatedDatas);
    }

    @Override // com.google.crypto.tink.DeterministicAead
    public byte[] decryptDeterministically(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        return decryptInternal(ciphertext, associatedData);
    }
}
