package com.couchbase.lite;

import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
interface MutableArrayInterface extends ArrayInterface {
    MutableArrayInterface addArray(Array array);

    MutableArrayInterface addBlob(Blob blob);

    MutableArrayInterface addBoolean(boolean z);

    MutableArrayInterface addDate(Date date);

    MutableArrayInterface addDictionary(Dictionary dictionary);

    MutableArrayInterface addDouble(double d);

    MutableArrayInterface addFloat(float f);

    MutableArrayInterface addInt(int i);

    MutableArrayInterface addLong(long j);

    MutableArrayInterface addNumber(Number number);

    MutableArrayInterface addString(String str);

    MutableArrayInterface addValue(Object obj);

    @Override // com.couchbase.lite.ArrayInterface
    MutableArrayInterface getArray(int i);

    @Override // com.couchbase.lite.ArrayInterface
    MutableDictionaryInterface getDictionary(int i);

    MutableArrayInterface insertArray(int i, Array array);

    MutableArrayInterface insertBlob(int i, Blob blob);

    MutableArrayInterface insertBoolean(int i, boolean z);

    MutableArrayInterface insertDate(int i, Date date);

    MutableArrayInterface insertDictionary(int i, Dictionary dictionary);

    MutableArrayInterface insertDouble(int i, double d);

    MutableArrayInterface insertFloat(int i, float f);

    MutableArrayInterface insertInt(int i, int i2);

    MutableArrayInterface insertLong(int i, long j);

    MutableArrayInterface insertNumber(int i, Number number);

    MutableArrayInterface insertString(int i, String str);

    MutableArrayInterface insertValue(int i, Object obj);

    MutableArrayInterface remove(int i);

    MutableArrayInterface setArray(int i, Array array);

    MutableArrayInterface setBlob(int i, Blob blob);

    MutableArrayInterface setBoolean(int i, boolean z);

    MutableArrayInterface setData(List<Object> list);

    MutableArrayInterface setDate(int i, Date date);

    MutableArrayInterface setDictionary(int i, Dictionary dictionary);

    MutableArrayInterface setDouble(int i, double d);

    MutableArrayInterface setFloat(int i, float f);

    MutableArrayInterface setInt(int i, int i2);

    MutableArrayInterface setJSON(String str);

    MutableArrayInterface setLong(int i, long j);

    MutableArrayInterface setNumber(int i, Number number);

    MutableArrayInterface setString(int i, String str);

    MutableArrayInterface setValue(int i, Object obj);
}
