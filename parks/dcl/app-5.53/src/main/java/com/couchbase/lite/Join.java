package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Join {
    private final DataSource dataSource;
    private final Type type;

    enum Type {
        INNER("INNER"),
        LEFT_OUTER("LEFT OUTER"),
        CROSS("CROSS");

        private final String tag;

        Type(String str) {
            this.tag = str;
        }

        public String getTag() {
            return this.tag;
        }
    }

    public static final class On extends Join {
        private Expression onExpression;

        private On(Type type, DataSource dataSource) {
            super(type, dataSource);
        }

        public Join on(Expression expression) {
            Preconditions.assertNotNull(expression, "expression");
            this.onExpression = expression;
            return this;
        }

        @Override // com.couchbase.lite.Join
        Object asJSON() {
            HashMap map = new HashMap();
            map.put("JOIN", ((Join) this).type.getTag());
            map.put("ON", this.onExpression.asJSON());
            map.putAll(((Join) this).dataSource.asJSON());
            return map;
        }
    }

    public static On join(DataSource dataSource) {
        return innerJoin(dataSource);
    }

    public static On innerJoin(DataSource dataSource) {
        Preconditions.assertNotNull(dataSource, "data source");
        return new On(Type.INNER, dataSource);
    }

    public static On leftJoin(DataSource dataSource) {
        Preconditions.assertNotNull(dataSource, "data source");
        return leftOuterJoin(dataSource);
    }

    public static On leftOuterJoin(DataSource dataSource) {
        Preconditions.assertNotNull(dataSource, "data source");
        return new On(Type.LEFT_OUTER, dataSource);
    }

    public static Join crossJoin(DataSource dataSource) {
        Preconditions.assertNotNull(dataSource, "data source");
        return new Join(Type.CROSS, dataSource);
    }

    private Join(Type type, DataSource dataSource) {
        Preconditions.assertNotNull(type, "type");
        Preconditions.assertNotNull(dataSource, "data source");
        this.type = type;
        this.dataSource = dataSource;
    }

    Object asJSON() {
        HashMap map = new HashMap();
        map.put("JOIN", this.type.getTag());
        map.putAll(this.dataSource.asJSON());
        return map;
    }
}
