package com.couchbase.lite;

import com.couchbase.lite.internal.fleece.FLEncodable;
import com.couchbase.lite.internal.fleece.FLEncoder;
import com.couchbase.lite.internal.fleece.MCollection;
import com.couchbase.lite.internal.fleece.MContext;
import com.couchbase.lite.internal.fleece.MDict;
import com.couchbase.lite.internal.fleece.MValue;
import com.couchbase.lite.internal.utils.JSONUtils;
import com.couchbase.lite.internal.utils.Preconditions;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.ConcurrentModificationException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes3.dex */
public class Dictionary implements DictionaryInterface, FLEncodable, Iterable<String> {
    protected final MDict internalDict;
    protected final Object lock;

    private class DictionaryIterator implements Iterator<String> {
        private final Iterator<String> iterator;
        private final long mutations;

        DictionaryIterator() {
            this.mutations = Dictionary.this.internalDict.getLocalMutationCount();
            this.iterator = Dictionary.this.getKeys().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.iterator.hasNext();
        }

        @Override // java.util.Iterator
        public String next() {
            if (Dictionary.this.internalDict.getLocalMutationCount() != this.mutations) {
                throw new ConcurrentModificationException("Dictionary modified during iteration");
            }
            return this.iterator.next();
        }
    }

    Dictionary() {
        this(new MDict());
    }

    Dictionary(MValue mValue, MCollection mCollection) {
        this(new MDict(mValue, mCollection));
    }

    protected Dictionary(MDict mDict) {
        this.internalDict = mDict;
        MContext context = mDict.getContext();
        BaseDatabase database = context == null ? null : context.getDatabase();
        this.lock = database == null ? new Object() : database.getDbLock();
    }

    public MutableDictionary toMutable() {
        MutableDictionary mutableDictionary;
        synchronized (this.lock) {
            mutableDictionary = new MutableDictionary(this);
        }
        return mutableDictionary;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public int count() {
        int iCount;
        synchronized (this.lock) {
            iCount = (int) this.internalDict.count();
        }
        return iCount;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public boolean contains(String str) {
        boolean z;
        Preconditions.assertNotNull(str, "key");
        synchronized (this.lock) {
            z = !this.internalDict.get(str).isEmpty();
        }
        return z;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public List<String> getKeys() {
        List<String> keys;
        synchronized (this.lock) {
            keys = this.internalDict.getKeys();
        }
        return keys;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Object getValue(String str) {
        Object objAsNative;
        Preconditions.assertNotNull(str, "key");
        synchronized (this.lock) {
            objAsNative = this.internalDict.get(str).asNative(this.internalDict);
        }
        return objAsNative;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public String getString(String str) {
        String str2;
        Preconditions.assertNotNull(str, "key");
        synchronized (this.lock) {
            try {
                Object objAsNative = this.internalDict.get(str).asNative(this.internalDict);
                str2 = objAsNative instanceof String ? (String) objAsNative : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Number getNumber(String str) {
        Number numberAsNumber;
        Preconditions.assertNotEmpty(str, "key");
        synchronized (this.lock) {
            numberAsNumber = CBLConverter.asNumber(this.internalDict.get(str).asNative(this.internalDict));
        }
        return numberAsNumber;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public int getInt(String str) {
        int iAsInteger;
        Preconditions.assertNotNull(str, "key");
        synchronized (this.lock) {
            iAsInteger = CBLConverter.asInteger(this.internalDict.get(str), this.internalDict);
        }
        return iAsInteger;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public long getLong(String str) {
        long jAsLong;
        Preconditions.assertNotNull(str, "key");
        synchronized (this.lock) {
            jAsLong = CBLConverter.asLong(this.internalDict.get(str), this.internalDict);
        }
        return jAsLong;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public float getFloat(String str) {
        float fAsFloat;
        Preconditions.assertNotNull(str, "key");
        synchronized (this.lock) {
            fAsFloat = CBLConverter.asFloat(this.internalDict.get(str), this.internalDict);
        }
        return fAsFloat;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public double getDouble(String str) {
        double dAsDouble;
        Preconditions.assertNotNull(str, "key");
        synchronized (this.lock) {
            dAsDouble = CBLConverter.asDouble(this.internalDict.get(str), this.internalDict);
        }
        return dAsDouble;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public boolean getBoolean(String str) {
        boolean zAsBoolean;
        Preconditions.assertNotNull(str, "key");
        synchronized (this.lock) {
            zAsBoolean = CBLConverter.asBoolean(this.internalDict.get(str).asNative(this.internalDict));
        }
        return zAsBoolean;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Blob getBlob(String str) {
        Blob blob;
        Preconditions.assertNotNull(str, "key");
        synchronized (this.lock) {
            try {
                Object objAsNative = this.internalDict.get(str).asNative(this.internalDict);
                blob = objAsNative instanceof Blob ? (Blob) objAsNative : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return blob;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Date getDate(String str) {
        return JSONUtils.toDate(getString((String) Preconditions.assertNotNull(str, "key")));
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Array getArray(String str) {
        Array array;
        Preconditions.assertNotNull(str, "key");
        synchronized (this.lock) {
            try {
                Object objAsNative = this.internalDict.get(str).asNative(this.internalDict);
                array = objAsNative instanceof Array ? (Array) objAsNative : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return array;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Dictionary getDictionary(String str) {
        Dictionary dictionary;
        Preconditions.assertNotNull(str, "key");
        synchronized (this.lock) {
            try {
                Object objAsNative = this.internalDict.get(str).asNative(this.internalDict);
                dictionary = objAsNative instanceof Dictionary ? (Dictionary) objAsNative : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dictionary;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        synchronized (this.lock) {
            try {
                for (String str : this.internalDict.getKeys()) {
                    map.put(str, Fleece.toObject(this.internalDict.get(str).asNative(this.internalDict)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public String toJSON() throws CouchbaseLiteException {
        try {
            FLEncoder.JSONEncoder jSONEncoder = FLEncoder.getJSONEncoder();
            try {
                this.internalDict.encodeTo(jSONEncoder);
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
            throw CouchbaseLiteException.convertException(e, "Cannot encode dictionary: " + this);
        }
    }

    @Override // java.lang.Iterable
    public Iterator<String> iterator() {
        return new DictionaryIterator();
    }

    @Override // com.couchbase.lite.internal.fleece.FLEncodable
    public void encodeTo(FLEncoder fLEncoder) {
        this.internalDict.encodeTo(fLEncoder);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Dictionary)) {
            return false;
        }
        Dictionary dictionary = (Dictionary) obj;
        if (dictionary.count() != count()) {
            return false;
        }
        for (String str : this) {
            Object value = getValue(str);
            if (value != null) {
                if (!value.equals(dictionary.getValue(str))) {
                    return false;
                }
            } else if (dictionary.getValue(str) != null || !dictionary.contains(str)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = 0;
        for (String str : this) {
            Object value = getValue(str);
            iHashCode += str.hashCode() ^ (value == null ? 0 : value.hashCode());
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Dictionary{(");
        sb.append(this.internalDict.getStateString());
        sb.append(')');
        boolean z = true;
        for (String str : getKeys()) {
            if (!z) {
                sb.append(", ");
            } else {
                sb.append(SafeJsonPrimitive.NULL_CHAR);
                z = false;
            }
            sb.append(str);
            sb.append("=>");
            sb.append(getValue(str));
        }
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }

    protected boolean isEmpty() {
        return count() == 0;
    }
}
