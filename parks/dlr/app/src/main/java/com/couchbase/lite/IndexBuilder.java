package com.couchbase.lite;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class IndexBuilder extends AbstractIndexBuilder {
    private IndexBuilder() {
    }

    public static PredictiveIndex predictiveIndex(String str, Expression expression, List<String> list) {
        return new PredictiveIndex(str, expression, list);
    }
}
