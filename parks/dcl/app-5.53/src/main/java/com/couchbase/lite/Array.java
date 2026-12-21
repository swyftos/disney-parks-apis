package com.couchbase.lite;

import com.couchbase.lite.internal.fleece.FLEncodable;
import com.couchbase.lite.internal.fleece.FLEncoder;
import com.couchbase.lite.internal.fleece.MArray;
import com.couchbase.lite.internal.fleece.MCollection;
import com.couchbase.lite.internal.fleece.MContext;
import com.couchbase.lite.internal.fleece.MValue;
import com.couchbase.lite.internal.utils.JSONUtils;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Array implements ArrayInterface, FLEncodable, Iterable<Object> {
    protected final MArray internalArray;
    protected final Object lock;

    private class ArrayIterator implements Iterator<Object> {
        private int index;
        private final long mutations;

        ArrayIterator() {
            this.mutations = Array.this.internalArray.getLocalMutationCount();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index < Array.this.count();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (Array.this.internalArray.getLocalMutationCount() != this.mutations) {
                throw new ConcurrentModificationException("Array modified during iteration");
            }
            Array array = Array.this;
            int i = this.index;
            this.index = i + 1;
            return array.getValue(i);
        }
    }

    protected Array() {
        this(new MArray());
    }

    Array(MValue mValue, MCollection mCollection) {
        this(new MArray(mValue, mCollection));
    }

    protected Array(MArray mArray) {
        this.internalArray = mArray;
        MContext context = mArray.getContext();
        BaseDatabase database = context == null ? null : context.getDatabase();
        this.lock = database == null ? new Object() : database.getDbLock();
    }

    public MutableArray toMutable() {
        MutableArray mutableArray;
        synchronized (this.lock) {
            mutableArray = new MutableArray(this);
        }
        return mutableArray;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public final int count() {
        int iCount;
        synchronized (this.lock) {
            iCount = (int) this.internalArray.count();
        }
        return iCount;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public Object getValue(int i) {
        Object objAsNative;
        synchronized (this.lock) {
            objAsNative = getMValue(this.internalArray, i).asNative(this.internalArray);
        }
        return objAsNative;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public String getString(int i) {
        String str;
        synchronized (this.lock) {
            Object objAsNative = getMValue(this.internalArray, i).asNative(this.internalArray);
            str = !(objAsNative instanceof String) ? null : (String) objAsNative;
        }
        return str;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public Number getNumber(int i) {
        Number numberAsNumber;
        synchronized (this.lock) {
            numberAsNumber = CBLConverter.asNumber(getMValue(this.internalArray, i).asNative(this.internalArray));
        }
        return numberAsNumber;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public int getInt(int i) {
        int iAsInteger;
        synchronized (this.lock) {
            iAsInteger = CBLConverter.asInteger(getMValue(this.internalArray, i), this.internalArray);
        }
        return iAsInteger;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public long getLong(int i) {
        long jAsLong;
        synchronized (this.lock) {
            jAsLong = CBLConverter.asLong(getMValue(this.internalArray, i), this.internalArray);
        }
        return jAsLong;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public float getFloat(int i) {
        float fAsFloat;
        synchronized (this.lock) {
            fAsFloat = CBLConverter.asFloat(getMValue(this.internalArray, i), this.internalArray);
        }
        return fAsFloat;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public double getDouble(int i) {
        double dAsDouble;
        synchronized (this.lock) {
            dAsDouble = CBLConverter.asDouble(getMValue(this.internalArray, i), this.internalArray);
        }
        return dAsDouble;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public boolean getBoolean(int i) {
        boolean zAsBoolean;
        synchronized (this.lock) {
            zAsBoolean = CBLConverter.asBoolean(getMValue(this.internalArray, i).asNative(this.internalArray));
        }
        return zAsBoolean;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public Blob getBlob(int i) {
        Blob blob;
        synchronized (this.lock) {
            Object objAsNative = getMValue(this.internalArray, i).asNative(this.internalArray);
            blob = !(objAsNative instanceof Blob) ? null : (Blob) objAsNative;
        }
        return blob;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public Date getDate(int i) {
        return JSONUtils.toDate(getString(i));
    }

    @Override // com.couchbase.lite.ArrayInterface
    public Array getArray(int i) {
        Array array;
        synchronized (this.lock) {
            Object objAsNative = getMValue(this.internalArray, i).asNative(this.internalArray);
            array = !(objAsNative instanceof Array) ? null : (Array) objAsNative;
        }
        return array;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public Dictionary getDictionary(int i) {
        Dictionary dictionary;
        synchronized (this.lock) {
            Object objAsNative = getMValue(this.internalArray, i).asNative(this.internalArray);
            dictionary = !(objAsNative instanceof Dictionary) ? null : (Dictionary) objAsNative;
        }
        return dictionary;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public List<Object> toList() {
        ArrayList arrayList;
        synchronized (this.lock) {
            try {
                int iCount = (int) this.internalArray.count();
                arrayList = new ArrayList(iCount);
                for (int i = 0; i < iCount; i++) {
                    arrayList.add(Fleece.toObject(getMValue(this.internalArray, i).asNative(this.internalArray)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public String toJSON() throws CouchbaseLiteException {
        try {
            FLEncoder.JSONEncoder jSONEncoder = FLEncoder.getJSONEncoder();
            try {
                this.internalArray.encodeTo(jSONEncoder);
                String strFinishJSON = jSONEncoder.finishJSON();
                jSONEncoder.close();
                return strFinishJSON;
            } catch (Throwable th) {
                if (jSONEncoder != null) {
                    try {
                        jSONEncoder.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e, "Cannot encode array: " + this);
        }
    }

    @Override // java.lang.Iterable
    public Iterator<Object> iterator() {
        return new ArrayIterator();
    }

    @Override // com.couchbase.lite.internal.fleece.FLEncodable
    public void encodeTo(FLEncoder fLEncoder) {
        this.internalArray.encodeTo(fLEncoder);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Array)) {
            return false;
        }
        Iterator<Object> it = iterator();
        Iterator<Object> it2 = ((Array) obj).iterator();
        while (it.hasNext() && it2.hasNext()) {
            if (!Objects.equals(it.next(), it2.next())) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public int hashCode() {
        Iterator<Object> it = iterator();
        int iHashCode = 1;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode = (iHashCode * 31) + (next == null ? 0 : next.hashCode());
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Array{(");
        sb.append(this.internalArray.getStateString());
        sb.append(')');
        int iCount = count();
        for (int i = 0; i < iCount; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(getValue(i));
        }
        sb.append('}');
        return sb.toString();
    }

    private MValue getMValue(MArray mArray, int i) {
        MValue mValue = mArray.get(i);
        if (!mValue.isEmpty()) {
            return mValue;
        }
        throw new ArrayIndexOutOfBoundsException("index " + i + " is not 0 <= index < " + count());
    }
}
