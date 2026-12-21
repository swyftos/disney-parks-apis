package org.pgpainless.algorithm;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public enum HashAlgorithm {
    MD5(1),
    SHA1(2),
    RIPEMD160(3),
    DOUBLE_SHA(4),
    MD2(5),
    TIGER_192(6),
    HAVAL_5_160(7),
    SHA256(8),
    SHA384(9),
    SHA512(10),
    SHA224(11);

    private static final Map<Integer, HashAlgorithm> MAP = new ConcurrentHashMap();
    private final int algorithmId;

    static {
        for (HashAlgorithm hashAlgorithm : values()) {
            MAP.put(Integer.valueOf(hashAlgorithm.algorithmId), hashAlgorithm);
        }
    }

    HashAlgorithm(int i) {
        this.algorithmId = i;
    }

    public int getAlgorithmId() {
        return this.algorithmId;
    }
}
