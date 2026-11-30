package io.jsonwebtoken;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface CompressionCodec {
    byte[] compress(byte[] bArr) throws CompressionException;

    byte[] decompress(byte[] bArr) throws CompressionException;

    String getAlgorithmName();
}
