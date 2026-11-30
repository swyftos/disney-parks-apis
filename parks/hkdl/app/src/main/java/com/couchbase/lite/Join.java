package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class Join {
    private final DataSource dataSource;
    private final Type type;

    public static final class On extends Join {
        private Expression onExpression;

        @Override // com.couchbase.lite.Join
        Object asJSON() {
            HashMap map = new HashMap();
            map.put("JOIN", ((Join) this).type.getTag());
            map.put("ON", this.onExpression.asJSON());
            map.putAll(((Join) this).dataSource.asJSON());
            return map;
        }

        public Join on(Expression expression) {
            Preconditions.assertNotNull(expression, "expression");
            this.onExpression = expression;
            return this;
        }

        private On(Type type, DataSource dataSource) {
            super(type, dataSource);
        }
    }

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

    public static Join crossJoin(DataSource dataSource) {
        Preconditions.assertNotNull(dataSource, "data source");
        return new Join(Type.CROSS, dataSource);
    }

    public static On innerJoin(DataSource dataSource) {
        Preconditions.assertNotNull(dataSource, "data source");
        return new On(Type.INNER, dataSource);
    }

    public static On join(DataSource dataSource) {
        return innerJoin(dataSource);
    }

    public static On leftJoin(DataSource dataSource) {
        Preconditions.assertNotNull(dataSource, "data source");
        return leftOuterJoin(dataSource);
    }

    public static On leftOuterJoin(DataSource dataSource) {
        Preconditions.assertNotNull(dataSource, "data source");
        return new On(Type.LEFT_OUTER, dataSource);
    }

    Object asJSON() {
        HashMap map = new HashMap();
        map.put("JOIN", this.type.getTag());
        map.putAll(this.dataSource.asJSON());
        return map;
    }

    private Join(Type type, DataSource dataSource) {
        Preconditions.assertNotNull(type, "type");
        Preconditions.assertNotNull(dataSource, "data source");
        this.type = type;
        this.dataSource = dataSource;
    }
}
