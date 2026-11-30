package io.jsonwebtoken.io;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface Serializer<T> {
    byte[] serialize(T t) throws SerializationException;
}
