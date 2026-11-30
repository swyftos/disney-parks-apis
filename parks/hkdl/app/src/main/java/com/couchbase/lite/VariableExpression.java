package com.couchbase.lite;

import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class VariableExpression extends Expression {
    private final String name;

    VariableExpression(String str) {
        this.name = str;
    }

    @Override // com.couchbase.lite.Expression
    Object asJSON() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("?" + this.name);
        return arrayList;
    }

    String getName() {
        return this.name;
    }
}
