package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class FullTextFunction {
    private FullTextFunction() {
    }

    public static Expression rank(IndexExpression indexExpression) {
        return new Expression.IdxExpression("RANK()", (IndexExpression) Preconditions.assertNotNull(indexExpression, "index"), new Expression[0]);
    }

    public static Expression match(IndexExpression indexExpression, String str) {
        return new Expression.IdxExpression("MATCH()", (IndexExpression) Preconditions.assertNotNull(indexExpression, "index"), Expression.string(str));
    }

    @Deprecated
    public static Expression rank(String str) {
        return new Expression.FunctionExpression("RANK()", Expression.string((String) Preconditions.assertNotNull(str, "indexName")));
    }

    @Deprecated
    public static Expression match(String str, String str2) {
        return new Expression.FunctionExpression("MATCH()", Expression.string((String) Preconditions.assertNotNull(str, "indexName")), Expression.string(str2));
    }
}
