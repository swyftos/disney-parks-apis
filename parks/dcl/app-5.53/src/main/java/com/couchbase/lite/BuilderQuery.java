package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Query;
import com.couchbase.lite.internal.utils.ClassUtils;
import com.couchbase.lite.internal.utils.JSONUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
abstract class BuilderQuery extends AbstractQuery {
    private DataSource from;
    private GroupBy groupBy;
    private Having having;
    private Joins joins;
    private Limit limit;
    private OrderBy orderBy;
    private Select select;
    private Expression where;

    BuilderQuery() {
    }

    public String toString() {
        return getClass().getSimpleName() + "{" + ClassUtils.objId(this) + ", json=" + marshalAsJSONSafely() + "}";
    }

    @Override // com.couchbase.lite.AbstractQuery
    protected final AbstractDatabase getDatabase() {
        return this.from.getDatabase();
    }

    @Override // com.couchbase.lite.AbstractQuery
    protected final C4Query prepQueryLocked(AbstractDatabase abstractDatabase) throws CouchbaseLiteException {
        String strMarshalAsJSONSafely = marshalAsJSONSafely();
        com.couchbase.lite.internal.logging.Log.d(AbstractQuery.DOMAIN, "JSON query: %s", strMarshalAsJSONSafely);
        if (strMarshalAsJSONSafely == null) {
            throw new CouchbaseLiteException("Failed to generate JSON query.");
        }
        try {
            return abstractDatabase.createJsonQuery(strMarshalAsJSONSafely);
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        }
    }

    void setSelect(Select select) {
        this.select = select;
    }

    void setFrom(DataSource dataSource) {
        this.from = dataSource;
    }

    void setJoins(Joins joins) {
        this.joins = joins;
    }

    void setWhere(Expression expression) {
        this.where = expression;
    }

    void setGroupBy(GroupBy groupBy) {
        this.groupBy = groupBy;
    }

    void setHaving(Having having) {
        this.having = having;
    }

    void setOrderBy(OrderBy orderBy) {
        this.orderBy = orderBy;
    }

    void setLimit(Limit limit) {
        this.limit = limit;
    }

    void copy(BuilderQuery builderQuery) {
        this.select = builderQuery.select;
        this.from = builderQuery.from;
        this.joins = builderQuery.joins;
        this.where = builderQuery.where;
        this.groupBy = builderQuery.groupBy;
        this.having = builderQuery.having;
        this.orderBy = builderQuery.orderBy;
        this.limit = builderQuery.limit;
        try {
            setParameters(builderQuery.getParameters());
        } catch (CouchbaseLiteException e) {
            throw new IllegalArgumentException("Failed copying query parameters", e);
        }
    }

    private String marshalAsJSONSafely() {
        try {
            return marshalAsJSON();
        } catch (JSONException e) {
            com.couchbase.lite.internal.logging.Log.w(LogDomain.QUERY, "Failed marshalling query as JSON query", e);
            return null;
        }
    }

    private String marshalAsJSON() throws JSONException {
        Object objAsJSON;
        HashMap map = new HashMap();
        Select select = this.select;
        if (select != null && select.isDistinct()) {
            map.put("DISTINCT", "true");
        }
        Select select2 = this.select;
        if (select2 != null && select2.hasSelectResults()) {
            map.put("WHAT", this.select.asJSON());
        }
        ArrayList arrayList = new ArrayList();
        Map<String, Object> mapAsJSON = this.from.asJSON();
        if (!mapAsJSON.isEmpty()) {
            arrayList.add(mapAsJSON);
        }
        Joins joins = this.joins;
        if (joins != null) {
            arrayList.addAll((List) joins.asJSON());
        }
        if (!arrayList.isEmpty()) {
            map.put("FROM", arrayList);
        }
        Expression expression = this.where;
        if (expression != null) {
            map.put("WHERE", expression.asJSON());
        }
        GroupBy groupBy = this.groupBy;
        if (groupBy != null) {
            map.put("GROUP_BY", groupBy.asJSON());
        }
        Having having = this.having;
        if (having != null && (objAsJSON = having.asJSON()) != null) {
            map.put("HAVING", objAsJSON);
        }
        OrderBy orderBy = this.orderBy;
        if (orderBy != null) {
            map.put("ORDER_BY", orderBy.asJSON());
        }
        Limit limit = this.limit;
        if (limit != null) {
            List list = (List) limit.asJSON();
            map.put("LIMIT", list.get(0));
            if (list.size() > 1) {
                map.put("OFFSET", list.get(1));
            }
        }
        JSONObject json = JSONUtils.toJSON((Map<?, ?>) map);
        return json == null ? json.toString() : JSONObjectInstrumentation.toString(json);
    }
}
