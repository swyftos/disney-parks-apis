package com.couchbase.lite;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class VariableExpression extends Expression {
    private final String name;

    VariableExpression(String str) {
        this.name = str;
    }

    String getName() {
        return this.name;
    }

    @Override // com.couchbase.lite.Expression
    Object asJSON() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("?" + this.name);
        return arrayList;
    }
}
