package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
class AbstractIndexBuilder {
    AbstractIndexBuilder() {
    }

    public static ValueIndex valueIndex(ValueIndexItem... valueIndexItemArr) {
        Preconditions.assertNotZero(valueIndexItemArr.length, "items");
        return new ValueIndex(valueIndexItemArr);
    }

    public static FullTextIndex fullTextIndex(FullTextIndexItem... fullTextIndexItemArr) {
        Preconditions.assertNotZero(fullTextIndexItemArr.length, "items");
        return new FullTextIndex(fullTextIndexItemArr);
    }
}
