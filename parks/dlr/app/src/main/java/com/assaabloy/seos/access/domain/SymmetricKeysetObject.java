package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.domain.KeysetFlags;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.util.SeosException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class SymmetricKeysetObject<T extends KeysetFlags> extends KeysetObject<T> implements AdfAware {
    private static int a = 1;
    private static int b;
    private EncryptionAlgorithm encryptionAlgorithm;

    public SymmetricKeysetObject(KeyNumber keyNumber, T t) {
        super(keyNumber, t);
    }

    private byte[] encodeWithKek() {
        byte[] bArrProtect = wrappingKeys().encryptionKey().protect(keys(this.encryptionAlgorithm));
        byte[] byteArray = new FluentOutputStream().write(bArrProtect).write(wrappingKeys().macKey().cmac(new FluentOutputStream().write(getKeyFlags().encode()).write(bArrProtect).toByteArray())).toByteArray();
        int i = a;
        int i2 = i & 23;
        int i3 = (i | 23) & (~i2);
        int i4 = i2 << 1;
        b = ((i3 ^ i4) + ((i3 & i4) << 1)) % 128;
        return byteArray;
    }

    byte[] encodeInPlain() throws IOException {
        FluentOutputStream fluentOutputStream = new FluentOutputStream();
        Iterator<SymmetricKey> it = keys(this.encryptionAlgorithm).iterator();
        int i = b;
        a = ((((i | 22) << 1) - (i ^ 22)) - 1) % 128;
        while (it.hasNext()) {
            int i2 = a + 113;
            b = i2 % 128;
            if (i2 % 2 != 0) {
                fluentOutputStream.write(it.next().getBytes());
                throw null;
            }
            fluentOutputStream.write(it.next().getBytes());
        }
        fluentOutputStream.write(new byte[this.encryptionAlgorithm.blockSize()]);
        byte[] byteArray = fluentOutputStream.toByteArray();
        int i3 = a + 97;
        b = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 47 / 0;
        }
        return byteArray;
    }

    EncryptionAlgorithm encryptionAlgorithm() {
        int i = b;
        EncryptionAlgorithm encryptionAlgorithm = this.encryptionAlgorithm;
        int i2 = i & 29;
        int i3 = (i | 29) & (~i2);
        int i4 = i2 << 1;
        int i5 = ((i3 | i4) << 1) - (i3 ^ i4);
        a = i5 % 128;
        if (i5 % 2 != 0) {
            return encryptionAlgorithm;
        }
        throw null;
    }

    protected abstract List<SymmetricKey> keys(EncryptionAlgorithm encryptionAlgorithm);

    @Override // com.assaabloy.seos.access.domain.KeysetObject, com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public byte[] seosData() throws IOException {
        byte[] bArrEncodeInPlain;
        int i = a;
        int i2 = i ^ 43;
        int i3 = ((i & 43) | i2) << 1;
        int i4 = -i2;
        int i5 = (i3 ^ i4) + ((i3 & i4) << 1);
        b = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
        if (this.encryptionAlgorithm == null) {
            throw new SeosException("Keyset has not been added to an ADF, encryption algorithm is null");
        }
        if (wrappingKeys() != null) {
            int i10 = b;
            a = ((((i10 & (-86)) | ((~i10) & 85)) - (~((i10 & 85) << 1))) - 1) % 128;
            bArrEncodeInPlain = encodeWithKek();
            a = (b + 67) % 128;
        } else {
            bArrEncodeInPlain = encodeInPlain();
            int i11 = a;
            b = (((i11 & 12) + (i11 | 12)) - 1) % 128;
        }
        byte[] byteArray = new FluentOutputStream().write(getKeyFlags().encode()).write(bArrEncodeInPlain).toByteArray();
        int i12 = a;
        int i13 = ((i12 ^ 79) | (i12 & 79)) << 1;
        int i14 = -(((~i12) & 79) | (i12 & (-80)));
        b = ((i13 & i14) + (i14 | i13)) % 128;
        return byteArray;
    }

    public void writtenTo(Oid oid, Diversifier diversifier, EncryptionAlgorithm encryptionAlgorithm, HashAlgorithm hashAlgorithm, int i) {
        int i2 = a;
        this.encryptionAlgorithm = encryptionAlgorithm;
        int i3 = i2 ^ 57;
        int i4 = ((i2 & 57) | i3) << 1;
        int i5 = -i3;
        b = ((i4 ^ i5) + ((i5 & i4) << 1)) % 128;
    }
}
