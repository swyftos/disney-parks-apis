package io.jsonwebtoken.io;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface Decoder<T, R> {
    R decode(T t) throws DecodingException;
}
