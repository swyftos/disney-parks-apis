package com.assaabloy.seos.access.crypto;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public enum HashAlgorithm {
    SHA_1((byte) 6, "HmacSHA1"),
    SHA_256((byte) 7, "HmacSHA256"),
    CMAC_AES((byte) 9, "N/A");

    private final byte id;
    private final String name;

    HashAlgorithm(byte b, String str) {
        this.id = b;
        this.name = str;
    }

    public static HashAlgorithm fromId(byte b) {
        HashAlgorithm hashAlgorithm = SHA_1;
        if (b == hashAlgorithm.id) {
            return hashAlgorithm;
        }
        HashAlgorithm hashAlgorithm2 = SHA_256;
        if (b == hashAlgorithm2.id) {
            return hashAlgorithm2;
        }
        HashAlgorithm hashAlgorithm3 = CMAC_AES;
        if (b == hashAlgorithm3.id) {
            return hashAlgorithm3;
        }
        throw new IllegalArgumentException("No hash algorithm with id " + ((int) b));
    }

    public byte algorithmId() {
        return this.id;
    }

    public String algorithmName() {
        return this.name;
    }
}
