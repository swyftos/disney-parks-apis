package io.jsonwebtoken.io;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface Deserializer<T> {
    T deserialize(byte[] bArr) throws DeserializationException;
}
