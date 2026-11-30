package com.venuenext.vncoredata.data.storage.database;

import java.util.List;

/* JADX INFO: loaded from: classes31.dex */
public interface KeyValueDao {
    void delete(KeyValue keyValue);

    void deleteAllEncrypted();

    List<KeyValue> getAll();

    KeyValue getValue(String str);

    void insert(KeyValue keyValue);
}
