package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class Ordering {
    abstract Object asJSON();

    public static class SortOrder extends Ordering {
        private final Expression expression;
        private boolean isAscending = true;

        SortOrder(Expression expression) {
            this.expression = expression;
        }

        public Ordering ascending() {
            this.isAscending = true;
            return this;
        }

        public Ordering descending() {
            this.isAscending = false;
            return this;
        }

        @Override // com.couchbase.lite.Ordering
        Object asJSON() {
            if (this.isAscending) {
                return this.expression.asJSON();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add("DESC");
            arrayList.add(this.expression.asJSON());
            return arrayList;
        }
    }

    public static SortOrder property(String str) {
        Preconditions.assertNotNull(str, "property");
        return expression(Expression.property(str));
    }

    public static SortOrder expression(Expression expression) {
        Preconditions.assertNotNull(expression, "expression");
        return new SortOrder(expression);
    }
}
