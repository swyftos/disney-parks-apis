package com.disney.wdpro.support.persistence;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public interface PersistenceManager<T> {
    T retrieveModelFromDisk(String str);

    T retrieveModelFromDiskWithoutSwid(String str);

    void writeModelToDisk(String str, T t);

    void writeModelToDiskWithoutSwid(String str, T t);
}
