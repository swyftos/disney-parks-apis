package com.assaabloy.seos.access.crypto;

import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.util.SeosException;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.macs.CMac;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.paddings.ISO7816d4Padding;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SymmetricKeyBc implements SymmetricKey {
    private static final int KEY_SIZE_IN_BYTES = 16;
    private final EncryptionAlgorithm encryptionAlgorithm;
    private final byte[] key;
    private final CipherParameters keyParameter;

    /* JADX INFO: renamed from: com.assaabloy.seos.access.crypto.SymmetricKeyBc$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$assaabloy$seos$access$crypto$EncryptionAlgorithm;

        static {
            int[] iArr = new int[EncryptionAlgorithm.values().length];
            $SwitchMap$com$assaabloy$seos$access$crypto$EncryptionAlgorithm = iArr;
            try {
                iArr[EncryptionAlgorithm.AES_128.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$assaabloy$seos$access$crypto$EncryptionAlgorithm[EncryptionAlgorithm.TRIPLE_DES_2K.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    protected SymmetricKeyBc(EncryptionAlgorithm encryptionAlgorithm, CipherParameters cipherParameters) {
        this.encryptionAlgorithm = encryptionAlgorithm;
        this.keyParameter = cipherParameters;
        this.key = null;
    }

    public SymmetricKeyBc(EncryptionAlgorithm encryptionAlgorithm, byte[] bArr) {
        DataValidator.notNull(encryptionAlgorithm, "encryptionAlgorithm");
        this.encryptionAlgorithm = encryptionAlgorithm;
        this.keyParameter = new KeyParameter(bArr);
        DataValidator.between(bArr.length, encryptionAlgorithm.keySize(), CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS, "key size");
        this.key = ArrayUtils.copy(bArr);
    }

    private byte[] cmac(BlockCipher blockCipher, byte[] bArr) {
        CMac cMac = new CMac(blockCipher);
        cMac.init(this.keyParameter);
        byte[] bArr2 = new byte[cMac.getMacSize()];
        cMac.update(bArr, 0, bArr.length);
        cMac.doFinal(bArr2, 0);
        return bArr2;
    }

    private BufferedBlockCipher createCipher(EncryptionAlgorithm encryptionAlgorithm, boolean z) {
        return z ? new PaddedBufferedBlockCipher(new CBCBlockCipher(createBlockCipher(encryptionAlgorithm)), new ISO7816d4Padding()) : new BufferedBlockCipher(new CBCBlockCipher(createBlockCipher(encryptionAlgorithm)));
    }

    private byte[] doCipher(BufferedBlockCipher bufferedBlockCipher, byte[] bArr) throws InvalidCipherTextException {
        byte[] bArr2 = new byte[bufferedBlockCipher.getOutputSize(bArr.length)];
        int iProcessBytes = bufferedBlockCipher.processBytes(bArr, 0, bArr.length, bArr2, 0);
        return Arrays.copyOf(bArr2, bufferedBlockCipher.doFinal(bArr2, iProcessBytes) + iProcessBytes);
    }

    private byte[] protectWithAesCs1(byte[] bArr) {
        int iBlockSize = this.encryptionAlgorithm.blockSize();
        byte[] bArrEncrypt = encrypt(bArr.length % iBlockSize != 0 ? Arrays.copyOf(bArr, (((bArr.length - 1) / iBlockSize) + 1) * iBlockSize) : bArr, new byte[iBlockSize], false);
        int length = bArr.length % iBlockSize;
        if (length != 0) {
            System.arraycopy(bArrEncrypt, bArrEncrypt.length - iBlockSize, bArrEncrypt, (((bArr.length / iBlockSize) - 1) * iBlockSize) + length, iBlockSize);
        }
        return Arrays.copyOf(bArrEncrypt, bArr.length);
    }

    private void verifyKeyCanDoCryptography() {
        byte[] bArr = this.key;
        if (bArr != null && bArr.length != this.encryptionAlgorithm.keySize()) {
            throw new IllegalStateException("Key is not of expected length");
        }
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public EncryptionAlgorithm algorithm() {
        return this.encryptionAlgorithm;
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public byte[] cmac(byte[] bArr) {
        verifyKeyCanDoCryptography();
        return cmac(createBlockCipher(this.encryptionAlgorithm), bArr);
    }

    protected BlockCipher createBlockCipher(EncryptionAlgorithm encryptionAlgorithm) {
        int iOrdinal = encryptionAlgorithm.ordinal();
        if (iOrdinal == 0) {
            return new DESedeEngine();
        }
        if (iOrdinal == 1) {
            return new AESEngine();
        }
        throw new SeosException("Encryption algorithm not supported: " + encryptionAlgorithm);
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public byte[] decrypt(byte[] bArr, byte[] bArr2, boolean z) {
        verifyKeyCanDoCryptography();
        try {
            ParametersWithIV parametersWithIV = new ParametersWithIV(this.keyParameter, bArr2);
            BufferedBlockCipher bufferedBlockCipherCreateCipher = createCipher(this.encryptionAlgorithm, z);
            bufferedBlockCipherCreateCipher.init(false, parametersWithIV);
            return doCipher(bufferedBlockCipherCreateCipher, bArr);
        } catch (Exception e) {
            throw new SeosException("Data decryption failed", e);
        }
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public SymmetricKey deriveNIST_800_108(byte[] bArr, int i, byte[] bArr2) {
        verifyKeyCanDoCryptography();
        byte[] bArr3 = new byte[16];
        byte b = (byte) i;
        int length = 0;
        int i2 = 0;
        while (length < 16) {
            byte b2 = (byte) (b + 1);
            byte[] bArrCmac = cmac(createBlockCipher(EncryptionAlgorithm.AES_128), new FluentOutputStream().write(bArr).write(b).write(bArr2).toByteArray());
            int iMin = bArrCmac.length >= 16 ? 16 : Math.min(bArrCmac.length, 16 - length);
            System.arraycopy(bArrCmac, 0, bArr3, i2, iMin);
            length += bArrCmac.length;
            i2 += iMin;
            b = b2;
        }
        return new SymmetricKeyBc(this.encryptionAlgorithm, bArr3);
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public void destroy() {
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public byte[] encrypt(byte[] bArr, byte[] bArr2, boolean z) {
        verifyKeyCanDoCryptography();
        try {
            ParametersWithIV parametersWithIV = new ParametersWithIV(this.keyParameter, bArr2);
            BufferedBlockCipher bufferedBlockCipherCreateCipher = createCipher(this.encryptionAlgorithm, z);
            bufferedBlockCipherCreateCipher.init(true, parametersWithIV);
            return doCipher(bufferedBlockCipherCreateCipher, bArr);
        } catch (InvalidCipherTextException e) {
            throw new SeosException("Data encryption failed", e);
        }
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public byte[] getBytes() {
        byte[] bArr = this.key;
        if (bArr != null) {
            return ArrayUtils.copy(bArr);
        }
        throw new IllegalStateException("Key data not available");
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public byte[] protect(List<SymmetricKey> list) {
        verifyKeyCanDoCryptography();
        FluentOutputStream fluentOutputStream = new FluentOutputStream();
        Iterator<SymmetricKey> it = list.iterator();
        while (it.hasNext()) {
            fluentOutputStream.write(protectWithAesCs1(it.next().getBytes()));
        }
        return fluentOutputStream.toByteArray();
    }
}
