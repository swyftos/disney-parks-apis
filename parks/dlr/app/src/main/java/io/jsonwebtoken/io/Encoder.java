package io.jsonwebtoken.io;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface Encoder<T, R> {
    R encode(T t) throws EncodingException;
}
