package com.couchbase.lite.internal.fleece;

import com.couchbase.lite.CouchbaseLiteError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MDict extends MCollection {
    private final FLDict baseDict;
    private long valCount;
    private final Map<String, MValue> values;

    public MDict() {
        super(MContext.NULL, true);
        this.values = new HashMap();
        this.baseDict = null;
    }

    public MDict(MDict mDict, boolean z) {
        super(mDict, z);
        HashMap map = new HashMap();
        this.values = map;
        map.putAll(mDict.values);
        this.baseDict = mDict.baseDict;
        this.valCount = mDict.valCount;
    }

    public MDict(MValue mValue, MCollection mCollection) {
        super(mValue, mCollection, mCollection != null && mCollection.hasMutableChildren());
        this.values = new HashMap();
        FLValue value = mValue.getValue();
        if (value == null) {
            this.baseDict = null;
            return;
        }
        FLDict fLDictAsFLDict = value.asFLDict();
        this.baseDict = fLDictAsFLDict;
        this.valCount = fLDictAsFLDict.count();
    }

    public long count() {
        return this.valCount;
    }

    public boolean contains(String str) {
        assertOpen();
        MValue mValue = this.values.get(str);
        if (mValue != null) {
            return !mValue.isEmpty();
        }
        FLDict fLDict = this.baseDict;
        return (fLDict == null || fLDict.get(str) == null) ? false : true;
    }

    public List<String> getKeys() throws Exception {
        assertOpen();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, MValue> entry : this.values.entrySet()) {
            if (!entry.getValue().isEmpty()) {
                arrayList.add(entry.getKey());
            }
        }
        FLDict fLDict = this.baseDict;
        if (fLDict == null || fLDict.count() <= 0) {
            return arrayList;
        }
        FLDictIterator it = this.baseDict.iterator();
        while (true) {
            try {
                String key = it.getKey();
                if (key != null) {
                    if (!this.values.containsKey(key)) {
                        arrayList.add(key);
                    }
                    it.next();
                } else {
                    it.close();
                    return arrayList;
                }
            } catch (Throwable th) {
                if (it != null) {
                    try {
                        it.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    public MValue get(String str) {
        assertOpen();
        MValue mValue = this.values.get(str);
        if (mValue != null) {
            return mValue;
        }
        FLDict fLDict = this.baseDict;
        FLValue fLValue = fLDict == null ? null : fLDict.get(str);
        if (fLValue == null) {
            return MValue.EMPTY;
        }
        MValue mValue2 = new MValue(fLValue);
        this.values.put(str, mValue2);
        return mValue2;
    }

    public void set(String str, MValue mValue) {
        if (!isMutable()) {
            throw new CouchbaseLiteError("Cannot set items in a non-mutable MDict");
        }
        assertOpen();
        boolean zIsEmpty = mValue.isEmpty();
        int i = !zIsEmpty ? 1 : 0;
        MValue mValue2 = this.values.get(str);
        if (mValue2 != null) {
            boolean zIsEmpty2 = mValue2.isEmpty();
            int i2 = !zIsEmpty2 ? 1 : 0;
            if (zIsEmpty && zIsEmpty2) {
                return;
            } else {
                this.valCount += (long) (i - i2);
            }
        } else {
            FLDict fLDict = this.baseDict;
            if (fLDict == null || fLDict.get(str) == null) {
                if (zIsEmpty) {
                    return;
                } else {
                    this.valCount++;
                }
            } else if (zIsEmpty) {
                this.valCount--;
            }
        }
        mutate();
        this.values.put(str, mValue);
    }

    public void remove(String str) {
        if (!isMutable()) {
            throw new CouchbaseLiteError("Cannot remove items in a non-mutable MDict");
        }
        set(str, MValue.EMPTY);
    }

    public void clear() throws Exception {
        if (!isMutable()) {
            throw new CouchbaseLiteError("Cannot clear items from a non-mutable MDict");
        }
        assertOpen();
        if (this.valCount == 0) {
            return;
        }
        mutate();
        this.values.clear();
        FLDict fLDict = this.baseDict;
        if (fLDict != null && fLDict.count() > 0) {
            FLDictIterator it = this.baseDict.iterator();
            while (true) {
                try {
                    String key = it.getKey();
                    if (key == null) {
                        break;
                    }
                    this.values.put(key, MValue.EMPTY);
                    it.next();
                } catch (Throwable th) {
                    if (it != null) {
                        try {
                            it.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            it.close();
        }
        this.valCount = 0L;
    }

    @Override // com.couchbase.lite.internal.fleece.Encodable
    public void encodeTo(FLEncoder fLEncoder) {
        assertOpen();
        if (!isMutated()) {
            FLDict fLDict = this.baseDict;
            if (fLDict != null) {
                fLEncoder.writeValue(fLDict);
                return;
            } else {
                fLEncoder.beginDict(0L);
                fLEncoder.endDict();
                return;
            }
        }
        fLEncoder.beginDict(this.valCount);
        for (Map.Entry<String, MValue> entry : this.values.entrySet()) {
            MValue value = entry.getValue();
            if (!value.isEmpty()) {
                fLEncoder.writeKey(entry.getKey());
                value.encodeTo(fLEncoder);
            }
        }
        FLDict fLDict2 = this.baseDict;
        if (fLDict2 != null && fLDict2.count() > 0) {
            FLDictIterator it = this.baseDict.iterator();
            while (true) {
                try {
                    String key = it.getKey();
                    if (key == null) {
                        break;
                    }
                    if (!this.values.containsKey(key)) {
                        fLEncoder.writeKey(key);
                        fLEncoder.writeValue(it.getValue());
                    }
                    it.next();
                } catch (Throwable th) {
                    if (it != null) {
                        try {
                            it.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            it.close();
        }
        fLEncoder.endDict();
    }
}
