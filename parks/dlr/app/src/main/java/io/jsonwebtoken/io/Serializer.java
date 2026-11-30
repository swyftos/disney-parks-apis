package io.jsonwebtoken.io;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface Serializer<T> {
    byte[] serialize(T t) throws SerializationException;
}
