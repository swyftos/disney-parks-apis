package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class SelectResult {
    private Expression selectExpression;

    public static final class From extends SelectResult {
        private From(Expression expression) {
            super(expression);
        }

        public SelectResult from(String str) {
            Preconditions.assertNotNull(str, "alias");
            setExpression(PropertyExpression.allFrom(str));
            return this;
        }
    }

    public static final class As extends SelectResult {
        private String alias;

        private As(Expression expression) {
            super(expression);
        }

        public As as(String str) {
            Preconditions.assertNotNull(str, "alias");
            this.alias = str;
            return this;
        }

        @Override // com.couchbase.lite.SelectResult
        Object asJSON() {
            Object objAsJSON = super.asJSON();
            if (this.alias == null) {
                return objAsJSON;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add("AS");
            arrayList.add(objAsJSON);
            arrayList.add(this.alias);
            return arrayList;
        }
    }

    public static As property(String str) {
        Preconditions.assertNotNull(str, "property");
        return new As(Expression.property(str));
    }

    public static As expression(Expression expression) {
        Preconditions.assertNotNull(expression, "expression");
        return new As(expression);
    }

    public static From all() {
        return new From(PropertyExpression.allFrom(null));
    }

    protected SelectResult(Expression expression) {
        this.selectExpression = expression;
    }

    protected final void setExpression(Expression expression) {
        this.selectExpression = expression;
    }

    Object asJSON() {
        return this.selectExpression.asJSON();
    }
}
