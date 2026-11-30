package io.jsonwebtoken.io;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface Deserializer<T> {
    T deserialize(byte[] bArr) throws DeserializationException;
}
