package io.jsonwebtoken.io;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface Encoder<T, R> {
    R encode(T t) throws EncodingException;
}
