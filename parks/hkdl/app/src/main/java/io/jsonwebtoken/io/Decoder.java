package io.jsonwebtoken.io;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface Decoder<T, R> {
    R decode(T t) throws DecodingException;
}
