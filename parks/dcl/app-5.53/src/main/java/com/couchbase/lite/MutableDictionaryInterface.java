package com.couchbase.lite;

import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface MutableDictionaryInterface extends DictionaryInterface {
    @Override // com.couchbase.lite.DictionaryInterface
    MutableArrayInterface getArray(String str);

    @Override // com.couchbase.lite.DictionaryInterface
    MutableDictionaryInterface getDictionary(String str);

    MutableDictionaryInterface remove(String str);

    MutableDictionaryInterface setArray(String str, Array array);

    MutableDictionaryInterface setBlob(String str, Blob blob);

    MutableDictionaryInterface setBoolean(String str, boolean z);

    MutableDictionaryInterface setData(Map<String, Object> map);

    MutableDictionaryInterface setDate(String str, Date date);

    MutableDictionaryInterface setDictionary(String str, Dictionary dictionary);

    MutableDictionaryInterface setDouble(String str, double d);

    MutableDictionaryInterface setFloat(String str, float f);

    MutableDictionaryInterface setInt(String str, int i);

    MutableDictionaryInterface setJSON(String str);

    MutableDictionaryInterface setLong(String str, long j);

    MutableDictionaryInterface setNumber(String str, Number number);

    MutableDictionaryInterface setString(String str, String str2);

    MutableDictionaryInterface setValue(String str, Object obj);
}
