package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class SelectResult {
    private Expression selectExpression;

    public static final class As extends SelectResult {
        private String alias;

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

        private As(Expression expression) {
            super(expression);
        }
    }

    public static final class From extends SelectResult {
        public SelectResult from(String str) {
            Preconditions.assertNotNull(str, "alias");
            setExpression(PropertyExpression.allFrom(str));
            return this;
        }

        private From(Expression expression) {
            super(expression);
        }
    }

    protected SelectResult(Expression expression) {
        this.selectExpression = expression;
    }

    public static From all() {
        return new From(PropertyExpression.allFrom(null));
    }

    public static As expression(Expression expression) {
        Preconditions.assertNotNull(expression, "expression");
        return new As(expression);
    }

    public static As property(String str) {
        Preconditions.assertNotNull(str, "property");
        return new As(Expression.property(str));
    }

    Object asJSON() {
        return this.selectExpression.asJSON();
    }

    protected final void setExpression(Expression expression) {
        this.selectExpression = expression;
    }
}
