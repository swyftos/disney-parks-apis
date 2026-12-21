package com.couchbase.lite;

import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
