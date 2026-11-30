package io.jsonwebtoken;

/* JADX INFO: loaded from: classes31.dex */
public interface CompressionCodecResolver {
    CompressionCodec resolveCompressionCodec(Header header) throws CompressionException;
}
