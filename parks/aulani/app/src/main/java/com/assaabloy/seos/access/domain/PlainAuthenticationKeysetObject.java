package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.crypto.SymmetricKeyBc;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.DataValidator;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class PlainAuthenticationKeysetObject extends SymmetricKeysetObject<AuthenticationKeysetFlags> {
    private final byte[] encryptionKey;
    private final byte[] kekEncKey;
    private final byte[] kekMacKey;
    private final byte[] macKey;

    static class Parser implements Parsable<PlainAuthenticationKeysetObject> {
        Parser() {
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return KeyNumber.isKeysetTag(seosTag) && KeysetFlags.getKeyType(bArr) == KeysetFlags.KeyType.AUTHENTICATION_KEY;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public PlainAuthenticationKeysetObject parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            KeyNumber keyNumberFromSeosTag = KeyNumber.fromSeosTag(seosTag);
            AuthenticationKeysetFlags authenticationKeysetFlagsFromKeysetData = AuthenticationKeysetFlags.fromKeysetData(bArr);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, authenticationKeysetFlagsFromKeysetData.getFlagSize(), bArr.length);
            int iKeySize = EncryptionAlgorithm.fromKeyData(bArrCopyOfRange).keySize();
            byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 4, iKeySize);
            bArr2[0] = null;
            bArr2[1] = null;
            int i = 4 - (authenticationKeysetFlagsFromKeysetData.isStaticKekRequired() ? 4 : 2);
            int i2 = 0;
            while (i < 4) {
                int i3 = i2 + iKeySize;
                bArr2[i] = Arrays.copyOfRange(bArrCopyOfRange, i2, i3);
                i++;
                i2 = i3;
            }
            return new PlainAuthenticationKeysetObject(keyNumberFromSeosTag, authenticationKeysetFlagsFromKeysetData, bArr2[2], bArr2[3], bArr2[0], bArr2[1]);
        }
    }

    public PlainAuthenticationKeysetObject(KeyNumber keyNumber, AuthenticationKeysetFlags authenticationKeysetFlags, byte[] bArr, byte[] bArr2) {
        this(keyNumber, authenticationKeysetFlags, bArr, bArr2, null, null);
    }

    public PlainAuthenticationKeysetObject(KeyNumber keyNumber, AuthenticationKeysetFlags authenticationKeysetFlags, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        super(keyNumber, authenticationKeysetFlags);
        DataValidator.length(bArr, 16, "encryptionKey");
        this.encryptionKey = ArrayUtils.copy(bArr);
        DataValidator.length(bArr2, 16, "macKey");
        this.macKey = ArrayUtils.copy(bArr2);
        if (authenticationKeysetFlags.isStaticKekRequired() && (bArr3 == null || bArr4 == null)) {
            throw new IllegalArgumentException("Static KEK required for key but KEK keys not provided");
        }
        this.kekEncKey = ArrayUtils.copy(bArr3);
        this.kekMacKey = ArrayUtils.copy(bArr4);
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
