package com.couchbase.lite;

import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface DictionaryInterface {
    boolean contains(String str);

    int count();

    ArrayInterface getArray(String str);

    Blob getBlob(String str);

    boolean getBoolean(String str);

    Date getDate(String str);

    DictionaryInterface getDictionary(String str);

    double getDouble(String str);

    float getFloat(String str);

    int getInt(String str);

    List<String> getKeys();

    long getLong(String str);

    Number getNumber(String str);

    String getString(String str);

    Object getValue(String str);

    String toJSON() throws CouchbaseLiteException;

    Map<String, Object> toMap();
}
