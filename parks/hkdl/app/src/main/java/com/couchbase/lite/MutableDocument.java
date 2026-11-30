package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Document;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class MutableDocument extends Document implements MutableDictionaryInterface {
    public MutableDocument() {
        this((String) null);
    }

    private static String createUUID() {
        return UUID.randomUUID().toString().toLowerCase(Locale.ENGLISH);
    }

    private MutableDictionary getMutableContent() {
        return (MutableDictionary) getContent();
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public /* bridge */ /* synthetic */ MutableDictionaryInterface setData(Map map) {
        return setData((Map<String, Object>) map);
    }

    @Override // com.couchbase.lite.Document, com.couchbase.lite.DictionaryInterface
    public String toJSON() {
        throw new CouchbaseLiteError("Mutable objects may not be encoded as JSON");
    }

    @Override // com.couchbase.lite.Document
    public MutableDocument toMutable() {
        return new MutableDocument(this);
    }

    public MutableDocument(String str) {
        this(null, str, null);
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDocument remove(String str) {
        getMutableContent().remove(str);
        return this;
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDocument setArray(String str, Array array) {
        return setValue(str, (Object) array);
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDocument setBlob(String str, Blob blob) {
        return setValue(str, (Object) blob);
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDocument setBoolean(String str, boolean z) {
        return setValue(str, (Object) Boolean.valueOf(z));
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDocument setData(Map<String, Object> map) {
        getMutableContent().setData(map);
        return this;
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDocument setDate(String str, Date date) {
        return setValue(str, (Object) date);
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDocument setDictionary(String str, Dictionary dictionary) {
        return setValue(str, (Object) dictionary);
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDocument setDouble(String str, double d) {
        return setValue(str, (Object) Double.valueOf(d));
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDocument setFloat(String str, float f) {
        return setValue(str, (Object) Float.valueOf(f));
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDocument setInt(String str, int i) {
        return setValue(str, (Object) Integer.valueOf(i));
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDocument setJSON(String str) {
        getMutableContent().setJSON(str);
        return this;
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDocument setLong(String str, long j) {
        return setValue(str, (Object) Long.valueOf(j));
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDocument setNumber(String str, Number number) {
        return setValue(str, (Object) number);
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDocument setString(String str, String str2) {
        return setValue(str, (Object) str2);
    }

    @Override // com.couchbase.lite.MutableDictionaryInterface
    public MutableDocument setValue(String str, Object obj) {
        getMutableContent().setValue(str, obj);
        return this;
    }

    public MutableDocument(Map<String, Object> map) {
        this((String) null, map);
    }

    public MutableDocument(String str, Map<String, Object> map) {
        this(null, str, null);
        if (map != null) {
            setData(map);
        }
    }

    @Override // com.couchbase.lite.Document, com.couchbase.lite.DictionaryInterface
    public MutableArray getArray(String str) {
        return getMutableContent().getArray(str);
    }

    @Override // com.couchbase.lite.Document, com.couchbase.lite.DictionaryInterface
    public MutableDictionary getDictionary(String str) {
        return getMutableContent().getDictionary(str);
    }

    public MutableDocument(String str, String str2) {
        this(null, str, null);
        setJSON(str2);
    }

    MutableDocument(Document document) {
        this(document.getCollection(), document.getId(), document.getC4doc());
        if (document.isMutable()) {
            setContent(document.getContent().toMutable());
        }
    }

    MutableDocument(String str, Document document) {
        this(document.getCollection(), str, null);
        setData(document.getContent().toMap());
    }

    private MutableDocument(Collection collection, String str, C4Document c4Document) {
        super(collection, str == null ? createUUID() : str, c4Document, true);
    }
}
