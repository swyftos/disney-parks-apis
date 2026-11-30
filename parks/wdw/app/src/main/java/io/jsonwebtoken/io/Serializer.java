package io.jsonwebtoken.io;

/* JADX INFO: loaded from: classes31.dex */
public interface Serializer<T> {
    byte[] serialize(T t) throws SerializationException;
}
