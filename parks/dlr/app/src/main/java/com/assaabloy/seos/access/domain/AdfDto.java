package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class AdfDto {
    private static final List<Parsable> PARSERS = ParserFactory.registeredParsers();
    private List<AdfDtoEntry> entries;

    /* JADX INFO: renamed from: com.assaabloy.seos.access.domain.AdfDto$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$assaabloy$seos$access$domain$KeysetFlags$KeyType;

        static {
            int[] iArr = new int[KeysetFlags.KeyType.values().length];
            $SwitchMap$com$assaabloy$seos$access$domain$KeysetFlags$KeyType = iArr;
            try {
                iArr[KeysetFlags.KeyType.PRIVACY_KEY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$assaabloy$seos$access$domain$KeysetFlags$KeyType[KeysetFlags.KeyType.AUTHENTICATION_KEY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$assaabloy$seos$access$domain$KeysetFlags$KeyType[KeysetFlags.KeyType.AUTHENTICATION_KEY_AKE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$assaabloy$seos$access$domain$KeysetFlags$KeyType[KeysetFlags.KeyType.SHARED_SECRET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private AdfDto() {
        this.entries = new ArrayList();
    }

    private SeosObject parseEntry(AdfDtoEntry adfDtoEntry, int i) {
        for (Parsable parsable : PARSERS) {
            if (parsable.canParse(adfDtoEntry.seosTag(), adfDtoEntry.seosTag(), adfDtoEntry.getValue())) {
                SeosObject seosObject = parsable.parse(adfDtoEntry.seosTag(), adfDtoEntry.seosTag(), adfDtoEntry.getValue());
                if (!(seosObject instanceof Oid) || i == 0) {
                    return seosObject;
                }
                Oid oid = (Oid) seosObject;
                if (oid.oidState() == Oid.State.ENABLED) {
                    throw new IllegalStateException("OID must be the first entry");
                }
                Oid oidStateAwareOid = Oid.stateAwareOid(oid);
                return new DataObject(oidStateAwareOid.seosTag(), oidStateAwareOid.seosData());
            }
        }
        StringBuilder sb = new StringBuilder("No parser available for object tag: ");
        sb.append(adfDtoEntry.seosTag().toHexString());
        throw new IllegalStateException(sb.toString());
    }

    private KeysetFlags parseKeysetFlags(byte[] bArr) {
        int i = AnonymousClass1.$SwitchMap$com$assaabloy$seos$access$domain$KeysetFlags$KeyType[KeysetFlags.getKeyType(bArr).ordinal()];
        if (i == 1) {
            return PrivacyKeysetFlags.fromKeysetData(bArr);
        }
        if (i == 2 || i == 3) {
            return AuthenticationKeysetFlags.fromKeysetData(bArr);
        }
        if (i == 4) {
            return SharedSecretKeysetFlags.fromKeysetData(bArr);
        }
        throw new IllegalStateException("Unknown keyset flag type");
    }

    /* JADX WARN: Type inference failed for: r13v5, types: [com.assaabloy.seos.access.domain.KeysetFlags] */
    static AdfDto serialize(Adf adf, KeyProtectionWrapProvider keyProtectionWrapProvider, Oid oid, Diversifier diversifier, EncryptionAlgorithm encryptionAlgorithm, HashAlgorithm hashAlgorithm) {
        Oid oid2;
        Diversifier diversifier2;
        EncryptionAlgorithm encryptionAlgorithm2;
        HashAlgorithm hashAlgorithm2;
        ArrayList arrayList = new ArrayList();
        for (WritableSeosObject writableSeosObject : adf.getSeosObjects()) {
            if (writableSeosObject instanceof AdfAware) {
                oid2 = oid;
                diversifier2 = diversifier;
                encryptionAlgorithm2 = encryptionAlgorithm;
                hashAlgorithm2 = hashAlgorithm;
                ((AdfAware) writableSeosObject).writtenTo(oid2, diversifier2, encryptionAlgorithm2, hashAlgorithm2, 0);
            } else {
                oid2 = oid;
                diversifier2 = diversifier;
                encryptionAlgorithm2 = encryptionAlgorithm;
                hashAlgorithm2 = hashAlgorithm;
            }
            if (writableSeosObject instanceof SymmetricKeysetObject) {
                SymmetricKeysetObject symmetricKeysetObject = (SymmetricKeysetObject) writableSeosObject;
                List<SymmetricKey> listKeys = symmetricKeysetObject.keys(EncryptionAlgorithm.AES_128);
                ArrayList arrayList2 = new ArrayList(listKeys.size());
                Iterator<SymmetricKey> it = listKeys.iterator();
                while (it.hasNext()) {
                    arrayList2.add(keyProtectionWrapProvider.protect(it.next()));
                }
                arrayList.add(AdfDtoEntry.keyset(symmetricKeysetObject.seosTag(), symmetricKeysetObject.getKeyFlags().encode(), arrayList2));
            } else {
                byte[] bArrSeosData = writableSeosObject.seosData();
                if (writableSeosObject.writeEmpty() || bArrSeosData.length > 0) {
                    arrayList.add(AdfDtoEntry.data(writableSeosObject.seosTag(), bArrSeosData));
                }
            }
            oid = oid2;
            diversifier = diversifier2;
            encryptionAlgorithm = encryptionAlgorithm2;
            hashAlgorithm = hashAlgorithm2;
        }
        return new AdfDto(arrayList);
    }

    Map<Integer, WritableSeosObject> deserialize(KeyProtectionUnwrapProvider keyProtectionUnwrapProvider) {
        SeosObject genericKeysetObject;
        HashMap map = new HashMap();
        int i = 0;
        for (AdfDtoEntry adfDtoEntry : this.entries) {
            if (adfDtoEntry.getType() == AdfDtoEntry.Type.KEYSET) {
                List<AdfKeysetProtectedKey> keys = adfDtoEntry.getKeys();
                ArrayList arrayList = new ArrayList(keys.size());
                Iterator<AdfKeysetProtectedKey> it = keys.iterator();
                while (it.hasNext()) {
                    arrayList.add(keyProtectionUnwrapProvider.unwrap(it.next()));
                }
                genericKeysetObject = new GenericKeysetObject(KeyNumber.fromSeosTag(adfDtoEntry.seosTag()), parseKeysetFlags(adfDtoEntry.getValue()), arrayList);
            } else {
                genericKeysetObject = (WritableSeosObject) parseEntry(adfDtoEntry, i);
            }
            int iTag = genericKeysetObject.seosTag().tag();
            if (map.containsKey(Integer.valueOf(iTag))) {
                StringBuilder sb = new StringBuilder("Tag number ");
                sb.append(iTag);
                sb.append(" already exists in this ADF");
                throw new IllegalArgumentException(sb.toString());
            }
            map.put(Integer.valueOf(iTag), genericKeysetObject);
            i++;
        }
        return map;
    }

    public List<AdfDtoEntry> getEntries() {
        return this.entries;
    }

    public void setEntries(List<AdfDtoEntry> list) {
        this.entries = list;
    }

    AdfDto(List<AdfDtoEntry> list) {
        ArrayList arrayList = new ArrayList();
        this.entries = arrayList;
        arrayList.addAll(list);
    }
}
