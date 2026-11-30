package io.jsonwebtoken;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface CompressionCodecResolver {
    CompressionCodec resolveCompressionCodec(Header header) throws CompressionException;
}
