package com.assaabloy.seos.access.commands;

import com.assaabloy.seos.access.auth.PrivacyKeyset;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.Diversifier;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.domain.SeosInputStream;
import com.assaabloy.seos.access.internal.b.d;
import com.assaabloy.seos.access.internal.b.f;
import com.assaabloy.seos.access.internal.b.j;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.util.SeosException;
import java.io.IOException;
import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class PrivacyUtils {
    private static final Logger LOGGER = LoggerFactory.getLogger(PrivacyUtils.class);

    private PrivacyUtils() {
    }

    private static byte[] decryptAndVerifySecureData(PrivacyKeyset privacyKeyset, f fVar, EncryptionAlgorithm encryptionAlgorithm, j jVar) {
        byte[] bArrCopy = ArrayUtils.copy(jVar.b);
        int iBlockSize = encryptionAlgorithm.blockSize();
        byte[] bArrCopyOf = Arrays.copyOf(bArrCopy, iBlockSize);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrCopy, iBlockSize, bArrCopy.length);
        SymmetricKeyPair symmetricKeyPairPrivacyKeys = privacyKeyset.privacyKeys(encryptionAlgorithm);
        byte[] bArrCmac = symmetricKeyPairPrivacyKeys.macKey().cmac(fVar.e());
        byte[] bArrCopyOf2 = bArrCmac != null ? Arrays.copyOf(bArrCmac, 8) : null;
        if (bArrCopyOf2 != null) {
            d.d(bArrCopyOf2, ArrayUtils.copy(fVar.b(f.b.MAC).b));
        }
        return symmetricKeyPairPrivacyKeys.encryptionKey().decrypt(bArrCopyOfRange, bArrCopyOf, false);
    }

    static SelectionResult parseSelectResponse(PrivacyKeyset privacyKeyset, byte[] bArr) {
        f fVarD = f.d(bArr);
        j jVarB = fVarD.b(f.b.ALGORITHM_INFO);
        try {
            EncryptionAlgorithm encryptionAlgorithmFromId = EncryptionAlgorithm.fromId(ArrayUtils.copy(jVarB.b)[0]);
            HashAlgorithm hashAlgorithmFromId = HashAlgorithm.fromId(ArrayUtils.copy(jVarB.b)[1]);
            j jVarB2 = fVarD.b(f.b.CRYPTOGRAM);
            byte[] bArrDecryptAndVerifySecureData = jVarB2 != null ? decryptAndVerifySecureData(privacyKeyset, fVarD, encryptionAlgorithmFromId, jVarB2) : Arrays.copyOfRange(bArr, jVarB.e().length, bArr.length);
            if (bArrDecryptAndVerifySecureData.length == 0) {
                throw new SeosException("Selection failed, no data in response");
            }
            try {
                SeosInputStream seosInputStream = new SeosInputStream(bArrDecryptAndVerifySecureData);
                return new SelectionResult(encryptionAlgorithmFromId, hashAlgorithmFromId, (Oid) seosInputStream.readObject(), (Diversifier) seosInputStream.readObject());
            } catch (IOException e) {
                throw new SeosException("Failed to read selection response", e);
            }
        } catch (IllegalArgumentException e2) {
            StringBuilder sb = new StringBuilder("Encryption or hash algorithm not supported: ");
            sb.append(e2.getMessage());
            throw new SeosException(sb.toString(), e2);
        }
    }
}
