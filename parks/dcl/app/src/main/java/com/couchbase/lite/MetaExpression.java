package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class MetaExpression extends Expression {
    private final String fromAlias;
    private final String keyPath;

    MetaExpression(String str) {
        this(str, null);
    }

    private MetaExpression(String str, String str2) {
        this.keyPath = str;
        this.fromAlias = str2;
    }

    public Expression from(String str) {
        Preconditions.assertNotNull(str, "fromAlias");
        return new MetaExpression(this.keyPath, str);
    }

    @Override // com.couchbase.lite.Expression
    Object asJSON() {
        String str;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        sb.append(".");
        if (this.fromAlias == null) {
            str = "";
        } else {
            str = this.fromAlias + ".";
        }
        sb.append(str);
        sb.append(this.keyPath);
        arrayList.add(sb.toString());
        return arrayList;
    }
}
