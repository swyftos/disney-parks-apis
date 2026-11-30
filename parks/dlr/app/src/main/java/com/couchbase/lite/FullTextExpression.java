package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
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

    private FullTextExpression(String str) {
        this.name = str;
    }

    @Deprecated
    public static FullTextExpression index(String str) {
        Preconditions.assertNotNull(str, PassesResourceConstants.AffiliationConstants.NAME);
        return new FullTextExpression(str);
    }

    @Deprecated
    public Expression match(String str) {
        Preconditions.assertNotNull(str, "query");
        return new FullTextMatchExpression(this.name, str);
    }
}
