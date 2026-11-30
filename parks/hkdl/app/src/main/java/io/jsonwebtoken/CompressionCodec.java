package io.jsonwebtoken;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface CompressionCodec {
    byte[] compress(byte[] bArr) throws CompressionException;

    byte[] decompress(byte[] bArr) throws CompressionException;

    String getAlgorithmName();
}
