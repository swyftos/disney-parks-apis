package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Deprecated
public final class FullTextExpression {
    private final String name;

    static final class FullTextMatchExpression extends Expression {
        private final String indexName;
        private final String text;

        FullTextMatchExpression(String str, String str2) {
            this.indexName = str;
            this.text = str2;
        }

        @Override // com.couchbase.lite.Expression
        Object asJSON() {
            return Arrays.asList("MATCH()", this.indexName, this.text);
        }
    }

    @Deprecated
    public static FullTextExpression index(String str) {
        Preconditions.assertNotNull(str, "name");
        return new FullTextExpression(str);
    }

    private FullTextExpression(String str) {
        this.name = str;
    }

    @Deprecated
    public Expression match(String str) {
        Preconditions.assertNotNull(str, "query");
        return new FullTextMatchExpression(this.name, str);
    }
}
