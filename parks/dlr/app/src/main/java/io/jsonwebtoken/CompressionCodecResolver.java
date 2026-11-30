package io.jsonwebtoken;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface CompressionCodecResolver {
    CompressionCodec resolveCompressionCodec(Header header) throws CompressionException;
}
