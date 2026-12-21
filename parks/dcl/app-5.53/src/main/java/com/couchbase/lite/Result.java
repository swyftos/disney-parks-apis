package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4QueryEnumerator;
import com.couchbase.lite.internal.fleece.FLArrayIterator;
import com.couchbase.lite.internal.fleece.FLEncoder;
import com.couchbase.lite.internal.fleece.FLValue;
import com.couchbase.lite.internal.fleece.MRoot;
import com.couchbase.lite.internal.utils.JSONUtils;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class Result implements ArrayInterface, DictionaryInterface, Iterable<String> {
    private final ResultContext context;
    private final long missingColumns;
    private final List<FLValue> values;

    Result(ResultContext resultContext, C4QueryEnumerator c4QueryEnumerator) {
        this.context = resultContext;
        this.values = extractColumns(c4QueryEnumerator.getColumns());
        this.missingColumns = c4QueryEnumerator.getMissingColumns();
    }

    @Override // com.couchbase.lite.ArrayInterface
    public int count() {
        assertOpen();
        return getColumnCount();
    }

    @Override // com.couchbase.lite.ArrayInterface
    public Object getValue(int i) {
        assertValid(i);
        return fleeceValueToObject(i);
    }

    @Override // com.couchbase.lite.ArrayInterface
    public String getString(int i) {
        assertValid(i);
        Object objFleeceValueToObject = fleeceValueToObject(i);
        if (objFleeceValueToObject instanceof String) {
            return (String) objFleeceValueToObject;
        }
        return null;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public Number getNumber(int i) {
        assertValid(i);
        return CBLConverter.asNumber(fleeceValueToObject(i));
    }

    @Override // com.couchbase.lite.ArrayInterface
    public int getInt(int i) {
        assertValid(i);
        FLValue fLValue = this.values.get(i);
        if (fLValue == null) {
            return 0;
        }
        return (int) fLValue.asInt();
    }

    @Override // com.couchbase.lite.ArrayInterface
    public long getLong(int i) {
        assertValid(i);
        FLValue fLValue = this.values.get(i);
        if (fLValue == null) {
            return 0L;
        }
        return fLValue.asInt();
    }

    @Override // com.couchbase.lite.ArrayInterface
    public float getFloat(int i) {
        assertValid(i);
        FLValue fLValue = this.values.get(i);
        if (fLValue == null) {
            return 0.0f;
        }
        return fLValue.asFloat();
    }

    @Override // com.couchbase.lite.ArrayInterface
    public double getDouble(int i) {
        assertValid(i);
        FLValue fLValue = this.values.get(i);
        if (fLValue == null) {
            return 0.0d;
        }
        return fLValue.asDouble();
    }

    @Override // com.couchbase.lite.ArrayInterface
    public boolean getBoolean(int i) {
        assertValid(i);
        FLValue fLValue = this.values.get(i);
        return fLValue != null && fLValue.asBool();
    }

    @Override // com.couchbase.lite.ArrayInterface
    public Blob getBlob(int i) {
        assertValid(i);
        Object objFleeceValueToObject = fleeceValueToObject(i);
        if (objFleeceValueToObject instanceof Blob) {
            return (Blob) objFleeceValueToObject;
        }
        return null;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public Date getDate(int i) {
        assertValid(i);
        return JSONUtils.toDate(getString(i));
    }

    @Override // com.couchbase.lite.ArrayInterface
    public Array getArray(int i) {
        assertValid(i);
        Object objFleeceValueToObject = fleeceValueToObject(i);
        if (objFleeceValueToObject instanceof Array) {
            return (Array) objFleeceValueToObject;
        }
        return null;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public Dictionary getDictionary(int i) {
        assertValid(i);
        Object objFleeceValueToObject = fleeceValueToObject(i);
        if (objFleeceValueToObject instanceof Dictionary) {
            return (Dictionary) objFleeceValueToObject;
        }
        return null;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public List<Object> toList() {
        assertOpen();
        int iCount = count();
        ArrayList arrayList = new ArrayList(iCount);
        for (int i = 0; i < iCount; i++) {
            arrayList.add(this.values.get(i).asObject());
        }
        return arrayList;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public List<String> getKeys() {
        assertOpen();
        return getColumnNames();
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Object getValue(String str) {
        assertOpen();
        int iIndexForColumnName = indexForColumnName((String) Preconditions.assertNotNull(str, "key"));
        if (isInBounds(iIndexForColumnName)) {
            return getValue(iIndexForColumnName);
        }
        return null;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public String getString(String str) {
        assertOpen();
        int iIndexForColumnName = indexForColumnName((String) Preconditions.assertNotNull(str, "key"));
        if (isInBounds(iIndexForColumnName)) {
            return getString(iIndexForColumnName);
        }
        return null;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Number getNumber(String str) {
        assertOpen();
        int iIndexForColumnName = indexForColumnName((String) Preconditions.assertNotNull(str, "key"));
        if (isInBounds(iIndexForColumnName)) {
            return getNumber(iIndexForColumnName);
        }
        return null;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public int getInt(String str) {
        assertOpen();
        int iIndexForColumnName = indexForColumnName((String) Preconditions.assertNotNull(str, "key"));
        if (isInBounds(iIndexForColumnName)) {
            return getInt(iIndexForColumnName);
        }
        return 0;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public long getLong(String str) {
        assertOpen();
        int iIndexForColumnName = indexForColumnName((String) Preconditions.assertNotNull(str, "key"));
        if (isInBounds(iIndexForColumnName)) {
            return getLong(iIndexForColumnName);
        }
        return 0L;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public float getFloat(String str) {
        assertOpen();
        int iIndexForColumnName = indexForColumnName((String) Preconditions.assertNotNull(str, "key"));
        if (isInBounds(iIndexForColumnName)) {
            return getFloat(iIndexForColumnName);
        }
        return 0.0f;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public double getDouble(String str) {
        assertOpen();
        int iIndexForColumnName = indexForColumnName((String) Preconditions.assertNotNull(str, "key"));
        if (isInBounds(iIndexForColumnName)) {
            return getDouble(iIndexForColumnName);
        }
        return 0.0d;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public boolean getBoolean(String str) {
        assertOpen();
        int iIndexForColumnName = indexForColumnName((String) Preconditions.assertNotNull(str, "key"));
        return isInBounds(iIndexForColumnName) && getBoolean(iIndexForColumnName);
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Blob getBlob(String str) {
        assertOpen();
        int iIndexForColumnName = indexForColumnName((String) Preconditions.assertNotNull(str, "key"));
        if (isInBounds(iIndexForColumnName)) {
            return getBlob(iIndexForColumnName);
        }
        return null;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Date getDate(String str) {
        assertOpen();
        int iIndexForColumnName = indexForColumnName((String) Preconditions.assertNotNull(str, "key"));
        if (isInBounds(iIndexForColumnName)) {
            return getDate(iIndexForColumnName);
        }
        return null;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Array getArray(String str) {
        assertOpen();
        int iIndexForColumnName = indexForColumnName((String) Preconditions.assertNotNull(str, "key"));
        if (isInBounds(iIndexForColumnName)) {
            return getArray(iIndexForColumnName);
        }
        return null;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Dictionary getDictionary(String str) {
        assertOpen();
        int iIndexForColumnName = indexForColumnName((String) Preconditions.assertNotNull(str, "key"));
        if (isInBounds(iIndexForColumnName)) {
            return getDictionary(iIndexForColumnName);
        }
        return null;
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public Map<String, Object> toMap() {
        assertOpen();
        int size = this.values.size();
        HashMap map = new HashMap(size);
        for (String str : getColumnNames()) {
            int iIndexForColumnName = indexForColumnName(str);
            if (iIndexForColumnName >= 0 && iIndexForColumnName < size) {
                map.put(str, this.values.get(iIndexForColumnName).asObject());
            }
        }
        return map;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public String toJSON() throws CouchbaseLiteException {
        assertOpen();
        int size = this.values.size();
        try {
            FLEncoder.JSONEncoder jSONEncoder = FLEncoder.getJSONEncoder();
            try {
                jSONEncoder.beginDict(size);
                for (String str : getColumnNames()) {
                    int iIndexForColumnName = indexForColumnName(str);
                    if (iIndexForColumnName >= 0 && iIndexForColumnName < size) {
                        jSONEncoder.writeKey(str);
                        jSONEncoder.writeValue(this.values.get(iIndexForColumnName));
                    }
                }
                jSONEncoder.endDict();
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
            throw CouchbaseLiteException.convertException(e, "Cannot encode result: " + this);
        }
    }

    @Override // com.couchbase.lite.DictionaryInterface
    public boolean contains(String str) {
        assertOpen();
        return isInBounds(indexForColumnName((String) Preconditions.assertNotNull(str, "key")));
    }

    @Override // java.lang.Iterable
    public Iterator<String> iterator() {
        return getKeys().iterator();
    }

    private Object fleeceValueToObject(int i) {
        Object objAsNative;
        FLValue fLValue = this.values.get(i);
        if (fLValue == null) {
            return null;
        }
        AbstractDatabase abstractDatabase = (AbstractDatabase) Preconditions.assertNotNull(this.context.getDatabase(), "db");
        MRoot mRoot = new MRoot(this.context, fLValue, false);
        synchronized (abstractDatabase.getDbLock()) {
            objAsNative = mRoot.asNative();
        }
        return objAsNative;
    }

    private List<FLValue> extractColumns(FLArrayIterator fLArrayIterator) {
        ArrayList arrayList = new ArrayList();
        int columnCount = getColumnCount();
        for (int i = 0; i < columnCount; i++) {
            arrayList.add(fLArrayIterator.getValueAt(i));
        }
        return arrayList;
    }

    private int getColumnCount() {
        return this.context.getResultSet().getColumnCount();
    }

    private List<String> getColumnNames() {
        return this.context.getResultSet().getColumnNames();
    }

    private int indexForColumnName(String str) {
        int columnIndex = this.context.getResultSet().getColumnIndex(str);
        if (columnIndex >= 0 && (this.missingColumns & (1 << columnIndex)) == 0) {
            return columnIndex;
        }
        return -1;
    }

    private boolean isInBounds(int i) {
        return i >= 0 && i < count();
    }

    private void assertOpen() {
        if (this.context.isClosed()) {
            throw new CouchbaseLiteError("Attempt to use a result after its containing ResultSet has been closed");
        }
    }

    private void assertValid(int i) {
        assertOpen();
        if (isInBounds(i)) {
            return;
        }
        throw new ArrayIndexOutOfBoundsException("index " + i + " is not 0 <= index < " + count());
    }
}
