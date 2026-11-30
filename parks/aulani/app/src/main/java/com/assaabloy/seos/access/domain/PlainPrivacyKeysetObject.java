package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.crypto.SymmetricKeyBc;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.DataValidator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class PlainPrivacyKeysetObject extends SymmetricKeysetObject<PrivacyKeysetFlags> {
    private final byte[] encryptionKey;
    private final byte[] kekEncKey;
    private final byte[] kekMacKey;
    private final byte[] macKey;

    static class Parser implements Parsable<PlainPrivacyKeysetObject> {
        Parser() {
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return KeyNumber.isKeysetTag(seosTag) && KeysetFlags.getKeyType(bArr) == KeysetFlags.KeyType.PRIVACY_KEY;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public PlainPrivacyKeysetObject parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            KeyNumber keyNumberFromSeosTag = KeyNumber.fromSeosTag(seosTag);
            PrivacyKeysetFlags privacyKeysetFlagsFromKeysetData = PrivacyKeysetFlags.fromKeysetData(bArr);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, privacyKeysetFlagsFromKeysetData.getFlagSize(), bArr.length);
            int iKeySize = EncryptionAlgorithm.fromKeyData(bArrCopyOfRange).keySize();
            return new PlainPrivacyKeysetObject(keyNumberFromSeosTag, privacyKeysetFlagsFromKeysetData, Arrays.copyOfRange(bArrCopyOfRange, 0, iKeySize), Arrays.copyOfRange(bArrCopyOfRange, iKeySize, iKeySize * 2));
        }
    }

    public PlainPrivacyKeysetObject(KeyNumber keyNumber, PrivacyKeysetFlags privacyKeysetFlags, byte[] bArr, byte[] bArr2) {
        this(keyNumber, privacyKeysetFlags, bArr, bArr2, null, null);
    }

    public PlainPrivacyKeysetObject(KeyNumber keyNumber, PrivacyKeysetFlags privacyKeysetFlags, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        super(keyNumber, privacyKeysetFlags);
        DataValidator.length(bArr, 16, "encryptionKey");
        this.encryptionKey = ArrayUtils.copy(bArr);
        DataValidator.length(bArr2, 16, "macKey");
        this.macKey = ArrayUtils.copy(bArr2);
        this.kekEncKey = ArrayUtils.copy(bArr3);
        this.kekMacKey = ArrayUtils.copy(bArr4);
    }

    public byte[] getEncryptionKey() {
        return ArrayUtils.copy(this.encryptionKey);
    }

    public byte[] getMacKey() {
        return ArrayUtils.copy(this.macKey);
    }

    @Override // com.assaabloy.seos.access.domain.SymmetricKeysetObject
    protected List<SymmetricKey> keys(EncryptionAlgorithm encryptionAlgorithm) {
        ArrayList arrayList = new ArrayList();
        byte[] bArr = this.kekEncKey;
        if (bArr != null && this.kekMacKey != null) {
            arrayList.add(new SymmetricKeyBc(encryptionAlgorithm, bArr));
            arrayList.add(new SymmetricKeyBc(encryptionAlgorithm, this.kekMacKey));
        }
        arrayList.add(new SymmetricKeyBc(encryptionAlgorithm, this.encryptionKey));
        arrayList.add(new SymmetricKeyBc(encryptionAlgorithm, this.macKey));
        return arrayList;
    }
}
