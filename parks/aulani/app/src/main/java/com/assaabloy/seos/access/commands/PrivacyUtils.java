package com.assaabloy.seos.access.commands;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.auth.PrivacyKeyset;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.Diversifier;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.domain.SeosInputStream;
import com.assaabloy.seos.access.domain.SeosObject;
import com.assaabloy.seos.access.util.SeosException;
import java.io.IOException;
import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import νεββρλνλοϕγώγθθ.ήήςςςςς;
import νεββρλνλοϕγώγθθ.ψψψψϕψψ;
import νεββρλνλοϕγώγθθ.ψψϕϕψψψ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class PrivacyUtils {
    private static final Logger LOGGER = LoggerFactory.getLogger(PrivacyUtils.class);

    private PrivacyUtils() {
    }

    private static byte[] decryptAndVerifySecureData(PrivacyKeyset privacyKeyset, ψψϕϕψψψ r4, EncryptionAlgorithm encryptionAlgorithm, ψψψψϕψψ r6) {
        byte[] bArr = r6.о043E043Eоо043Eо();
        int iBlockSize = encryptionAlgorithm.blockSize();
        byte[] bArrCopyOf = Arrays.copyOf(bArr, iBlockSize);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, iBlockSize, bArr.length);
        SymmetricKeyPair symmetricKeyPairPrivacyKeys = privacyKeyset.privacyKeys(encryptionAlgorithm);
        byte[] bArr2 = ήήςςςςς.Ѽ047C047CѼ047C047C047C(symmetricKeyPairPrivacyKeys.macKey().cmac(r4.ооооо043Eо()));
        if (bArr2 != null) {
            ήήςςςςς.ѼѼѼ047C047C047C047C(bArr2, r4.ооо043E043Eоо(ψψϕϕψψψ.ψϕϕϕψψψ.ѸѸѸ04780478ѸѸ).о043E043Eоо043Eо());
        }
        return symmetricKeyPairPrivacyKeys.encryptionKey().decrypt(bArrCopyOfRange, bArrCopyOf, false);
    }

    static SelectionResult parseSelectResponse(PrivacyKeyset privacyKeyset, byte[] bArr) {
        ψψϕϕψψψ r0 = ψψϕϕψψψ.о043Eо043E043Eоо(bArr);
        ψψψψϕψψ r1 = r0.ооо043E043Eоо(ψψϕϕψψψ.ψϕϕϕψψψ.ѸѸ047804780478ѸѸ);
        try {
            EncryptionAlgorithm encryptionAlgorithmFromId = EncryptionAlgorithm.fromId(r1.о043E043Eоо043Eо()[0]);
            HashAlgorithm hashAlgorithmFromId = HashAlgorithm.fromId(r1.о043E043Eоо043Eо()[1]);
            ψψψψϕψψ r4 = r0.ооо043E043Eоо(ψψϕϕψψψ.ψϕϕϕψψψ.ѸѸ0478Ѹ0478ѸѸ);
            byte[] bArrDecryptAndVerifySecureData = r4 != null ? decryptAndVerifySecureData(privacyKeyset, r0, encryptionAlgorithmFromId, r4) : Arrays.copyOfRange(bArr, r1.о043Eо043Eо043Eо(), bArr.length);
            if (bArrDecryptAndVerifySecureData.length == 0) {
                throw new SeosException("Selection failed, no data in response");
            }
            try {
                SeosInputStream seosInputStream = new SeosInputStream(bArrDecryptAndVerifySecureData);
                SeosObject object = seosInputStream.readObject();
                SeosObject object2 = seosInputStream.readObject();
                new Object[]{encryptionAlgorithmFromId, hashAlgorithmFromId, object, object2};
                return new SelectionResult(encryptionAlgorithmFromId, hashAlgorithmFromId, (Oid) object, (Diversifier) object2);
            } catch (IOException e) {
                throw new SeosException("Failed to read selection response", e);
            }
        } catch (IllegalArgumentException e2) {
            throw new SeosException(GeneratedOutlineSupport.outline1("Encryption or hash algorithm not supported: ").append(e2.getMessage()).toString(), e2);
        }
    }
}
