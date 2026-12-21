package com.couchbase.lite;

import com.couchbase.lite.internal.fleece.MArray;
import com.couchbase.lite.internal.fleece.MCollection;
import com.couchbase.lite.internal.fleece.MValue;
import com.couchbase.lite.internal.utils.JSONUtils;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MutableArray extends Array implements MutableArrayInterface {
    @Override // com.couchbase.lite.MutableArrayInterface
    public /* bridge */ /* synthetic */ MutableArrayInterface setData(List list) {
        return setData((List<Object>) list);
    }

    public MutableArray() {
    }

    public MutableArray(List<Object> list) {
        setData(list);
    }

    public MutableArray(String str) {
        setJSON(str);
    }

    MutableArray(Array array) {
        super(new MArray(array.internalArray, true));
    }

    MutableArray(MValue mValue, MCollection mCollection) {
        super(mValue, mCollection);
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray setData(List<Object> list) {
        synchronized (this.lock) {
            try {
                this.internalArray.clear();
                Iterator<Object> it = list.iterator();
                while (it.hasNext()) {
                    this.internalArray.append(toFleece(it.next()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray setJSON(String str) {
        synchronized (this.lock) {
            try {
                try {
                    setData(JSONUtils.fromJSON(new JSONArray(str)));
                } catch (JSONException e) {
                    throw new IllegalArgumentException("Failed parsing JSON", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray setValue(int i, Object obj) {
        Object fleece = toFleece(obj);
        synchronized (this.lock) {
            try {
                long j = i;
                if (Fleece.willMutate(fleece, this.internalArray.get(j), this.internalArray) && !this.internalArray.set(j, fleece)) {
                    throw new IndexOutOfBoundsException("Array index " + i + " is out of range");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray setString(int i, String str) {
        return setValue(i, (Object) str);
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray setNumber(int i, Number number) {
        return setValue(i, (Object) number);
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray setInt(int i, int i2) {
        return setValue(i, (Object) Integer.valueOf(i2));
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray setLong(int i, long j) {
        return setValue(i, (Object) Long.valueOf(j));
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray setFloat(int i, float f) {
        return setValue(i, (Object) Float.valueOf(f));
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray setDouble(int i, double d) {
        return setValue(i, (Object) Double.valueOf(d));
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray setBoolean(int i, boolean z) {
        return setValue(i, (Object) Boolean.valueOf(z));
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray setBlob(int i, Blob blob) {
        return setValue(i, (Object) blob);
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray setDate(int i, Date date) {
        return setValue(i, (Object) date);
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray setArray(int i, Array array) {
        return setValue(i, (Object) array);
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray setDictionary(int i, Dictionary dictionary) {
        return setValue(i, (Object) dictionary);
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray addValue(Object obj) {
        Object fleece = toFleece(obj);
        synchronized (this.lock) {
            this.internalArray.append(fleece);
        }
        return this;
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray addString(String str) {
        return addValue((Object) str);
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray addNumber(Number number) {
        return addValue((Object) number);
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray addInt(int i) {
        return addValue((Object) Integer.valueOf(i));
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray addLong(long j) {
        return addValue((Object) Long.valueOf(j));
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray addFloat(float f) {
        return addValue((Object) Float.valueOf(f));
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray addDouble(double d) {
        return addValue((Object) Double.valueOf(d));
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray addBoolean(boolean z) {
        return addValue((Object) Boolean.valueOf(z));
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray addBlob(Blob blob) {
        return addValue((Object) blob);
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray addDate(Date date) {
        return addValue((Object) date);
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray addArray(Array array) {
        return addValue((Object) array);
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray addDictionary(Dictionary dictionary) {
        return addValue((Object) dictionary);
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray insertValue(int i, Object obj) {
        Object fleece = toFleece(obj);
        synchronized (this.lock) {
            try {
                if (!this.internalArray.insert(i, fleece)) {
                    throw new IndexOutOfBoundsException("Array index " + i + " is out of range");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray insertString(int i, String str) {
        return insertValue(i, (Object) str);
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray insertNumber(int i, Number number) {
        return insertValue(i, (Object) number);
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray insertInt(int i, int i2) {
        return insertValue(i, (Object) Integer.valueOf(i2));
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray insertLong(int i, long j) {
        return insertValue(i, (Object) Long.valueOf(j));
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray insertFloat(int i, float f) {
        return insertValue(i, (Object) Float.valueOf(f));
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray insertDouble(int i, double d) {
        return insertValue(i, (Object) Double.valueOf(d));
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray insertBoolean(int i, boolean z) {
        return insertValue(i, (Object) Boolean.valueOf(z));
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray insertBlob(int i, Blob blob) {
        return insertValue(i, (Object) blob);
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray insertDate(int i, Date date) {
        return insertValue(i, (Object) date);
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray insertArray(int i, Array array) {
        return insertValue(i, (Object) array);
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray insertDictionary(int i, Dictionary dictionary) {
        return insertValue(i, (Object) dictionary);
    }

    @Override // com.couchbase.lite.MutableArrayInterface
    public MutableArray remove(int i) {
        synchronized (this.lock) {
            try {
                if (!this.internalArray.remove(i, 1L)) {
                    throw new IndexOutOfBoundsException("Array index " + i + " is out of range");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    @Override // com.couchbase.lite.Array, com.couchbase.lite.ArrayInterface
    public MutableArray getArray(int i) {
        return (MutableArray) super.getArray(i);
    }

    @Override // com.couchbase.lite.Array, com.couchbase.lite.ArrayInterface
    public MutableDictionary getDictionary(int i) {
        return (MutableDictionary) super.getDictionary(i);
    }

    @Override // com.couchbase.lite.Array, com.couchbase.lite.ArrayInterface
    public String toJSON() {
        throw new CouchbaseLiteError("Mutable objects may not be encoded as JSON");
    }

    private Object toFleece(Object obj) {
        if (obj == this) {
            return ((Array) obj).toMutable();
        }
        return Fleece.toCBLObject(obj);
    }
}
