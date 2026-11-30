package com.couchbase.lite;

import com.couchbase.lite.internal.DbContext;
import com.couchbase.lite.internal.fleece.FLDict;
import com.couchbase.lite.internal.fleece.FLValue;
import com.couchbase.lite.internal.fleece.MCollection;
import com.couchbase.lite.internal.fleece.MContext;
import com.couchbase.lite.internal.fleece.MValue;
import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class MValueConverter {

    public static final class NativeValue<T> {
        public final boolean cacheIt;
        public final T nVal;

        public NativeValue(T t, boolean z) {
            this.cacheIt = z;
            this.nVal = t;
        }
    }

    protected MValueConverter() {
    }

    private boolean isOldAttachment(FLDict fLDict) {
        boolean z = (fLDict.get("digest") == null || fLDict.get("length") == null || fLDict.get("stub") == null || fLDict.get("revpos") == null) ? false : true;
        if (z) {
            com.couchbase.lite.internal.logging.Log.i(LogDomain.DATABASE, "Old style blob: " + fLDict.asDict());
        }
        return z;
    }

    private NativeValue<?> mValueToDictionary(MValue mValue, MCollection mCollection) {
        MContext context = mCollection.getContext();
        if (!(context instanceof DbContext)) {
            throw new CouchbaseLiteError("Context is not DbContext: " + context);
        }
        DbContext dbContext = (DbContext) context;
        FLDict fLDictAsFLDict = ((FLValue) Preconditions.assertNotNull(mValue.getValue(), "MValue")).asFLDict();
        FLValue fLValue = fLDictAsFLDict.get("@type");
        String strAsString = fLValue == null ? null : fLValue.asString();
        if ("blob".equals(strAsString) || (strAsString == null && isOldAttachment(fLDictAsFLDict))) {
            return new NativeValue<>(new Blob((BaseDatabase) Preconditions.assertNotNull(dbContext.getDatabase(), "database"), fLDictAsFLDict.asDict()), true);
        }
        return new NativeValue<>(mCollection.hasMutableChildren() ? new MutableDictionary(mValue, mCollection) : new Dictionary(mValue, mCollection), true);
    }

    protected NativeValue<?> toNative(MValue mValue, MCollection mCollection) {
        FLValue fLValue = (FLValue) Preconditions.assertNotNull(mValue.getValue(), "value");
        int type = fLValue.getType();
        if (type == 4) {
            return new NativeValue<>(new Blob("application/octet-stream", fLValue.asData()), false);
        }
        if (type != 5) {
            return type != 6 ? new NativeValue<>(fLValue.asObject(), false) : mValueToDictionary(mValue, (MCollection) Preconditions.assertNotNull(mCollection, "parent"));
        }
        return new NativeValue<>((mCollection == null || !mCollection.hasMutableChildren()) ? new Array(mValue, mCollection) : new MutableArray(mValue, mCollection), true);
    }
}
