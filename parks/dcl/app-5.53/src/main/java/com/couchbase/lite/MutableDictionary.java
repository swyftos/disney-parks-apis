package com.couchbase.lite;

import com.couchbase.lite.internal.fleece.MCollection;
import com.couchbase.lite.internal.fleece.MDict;
import com.couchbase.lite.internal.fleece.MValue;
import com.couchbase.lite.internal.utils.JSONUtils;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.Date;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MutableDictionary extends Dictionary implements MutableDictionaryInterface {
    @Override // com.couchbase.lite.MutableDictionaryInterface
    public /* bridge */ /* synthetic */ MutableDictionaryInterface setData(Map map) {
        return setData((Map<String, Object>) map);
    }

    public MutableDictionary() {
    }

    public MutableDictionary(Map<String, Object> map) {
        setData(map);
    }

    public MutableDictionary(String str) {
        setJSON(str);
    }

    MutableDictionary(Dictionary dictionary) {
        super(new MDict(dictionary.internalDict, true));
    }

    MutableDictionary(MValue mValue, MCollection mCollection) {
        super(mValue, mCollection);
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDictionary setData(Map<String, Object> map) {
        synchronized (this.lock) {
            try {
                this.internalDict.clear();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    this.internalDict.set((String) Preconditions.assertNotNull(entry.getKey(), "data key"), new MValue(toFleece(entry.getValue())));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDictionary setJSON(String str) {
        synchronized (this.lock) {
            try {
                try {
                    setData(JSONUtils.fromJSON(new JSONObject(str)));
                } catch (JSONException e) {
                    throw new IllegalArgumentException("Failed parsing JSON", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDictionary setValue(String str, Object obj) {
        Preconditions.assertNotNull(str, "key");
        Object fleece = toFleece(obj);
        synchronized (this.lock) {
            try {
                if (Fleece.willMutate(fleece, this.internalDict.get(str), this.internalDict)) {
                    this.internalDict.set(str, new MValue(fleece));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDictionary setString(String str, String str2) {
        return setValue(str, (Object) str2);
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDictionary setNumber(String str, Number number) {
        return setValue(str, (Object) number);
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDictionary setInt(String str, int i) {
        return setValue(str, (Object) Integer.valueOf(i));
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDictionary setLong(String str, long j) {
        return setValue(str, (Object) Long.valueOf(j));
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDictionary setFloat(String str, float f) {
        return setValue(str, (Object) Float.valueOf(f));
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDictionary setDouble(String str, double d) {
        return setValue(str, (Object) Double.valueOf(d));
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDictionary setBoolean(String str, boolean z) {
        return setValue(str, (Object) Boolean.valueOf(z));
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDictionary setBlob(String str, Blob blob) {
        return setValue(str, (Object) blob);
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDictionary setDate(String str, Date date) {
        return setValue(str, (Object) date);
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDictionary setArray(String str, Array array) {
        return setValue(str, (Object) array);
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDictionary setDictionary(String str, Dictionary dictionary) {
        return setValue(str, (Object) dictionary);
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDictionary remove(String str) {
        Preconditions.assertNotNull(str, "key");
        synchronized (this.lock) {
            this.internalDict.remove(str);
        }
        return this;
    }

    @Override // com.couchbase.lite.Dictionary, com.couchbase.lite.DictionaryInterface
    public MutableArray getArray(String str) {
        return (MutableArray) super.getArray(str);
    }

    @Override // com.couchbase.lite.Dictionary, com.couchbase.lite.DictionaryInterface
    public MutableDictionary getDictionary(String str) {
        return (MutableDictionary) super.getDictionary(str);
    }

    @Override // com.couchbase.lite.Dictionary, com.couchbase.lite.DictionaryInterface
    public String toJSON() {
        throw new CouchbaseLiteError("Mutable objects may not be encoded as JSON");
    }

    boolean isChanged() {
        boolean zIsMutated;
        synchronized (this.lock) {
            zIsMutated = this.internalDict.isMutated();
        }
        return zIsMutated;
    }

    private Object toFleece(Object obj) {
        if (obj == this) {
            return ((Dictionary) obj).toMutable();
        }
        return Fleece.toCBLObject(obj);
    }
}
