package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class PropertyExpression extends Expression {
    static final String PROPS_ALL = "";
    private final String fromAlias;
    private final String keyPath;

    PropertyExpression(String str) {
        this(str, null);
    }

    static PropertyExpression allFrom(String str) {
        return new PropertyExpression("", str);
    }

    @Override // com.couchbase.lite.Expression
    Object asJSON() {
        String str;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        sb.append(APCommerceConstants.POINT);
        if (this.fromAlias == null) {
            str = "";
        } else {
            str = this.fromAlias + APCommerceConstants.POINT;
        }
        sb.append(str);
        sb.append(this.keyPath);
        arrayList.add(sb.toString());
        return arrayList;
    }

    public Expression from(String str) {
        Preconditions.assertNotNull(str, "fromAlias");
        return new PropertyExpression(this.keyPath, str);
    }

    private PropertyExpression(String str, String str2) {
        this.keyPath = str;
        this.fromAlias = str2;
    }
}
