package com.apptentive.android.sdk.storage;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public interface Serializer {
    Object deserialize() throws SerializerException;

    void serialize(Object obj) throws SerializerException;
}
