package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class From extends BuilderQuery implements JoinRouter, WhereRouter, GroupByRouter, OrderByRouter, LimitRouter {
    From(BuilderQuery builderQuery, DataSource dataSource) {
        copy(builderQuery);
        setFrom(dataSource);
    }

    @Override // com.couchbase.lite.AbstractQuery, com.couchbase.lite.Query
    public /* bridge */ /* synthetic */ ListenerToken addChangeListener(QueryChangeListener queryChangeListener) {
        return super.addChangeListener(queryChangeListener);
    }

    @Override // com.couchbase.lite.AbstractQuery, com.couchbase.lite.Query
    public /* bridge */ /* synthetic */ ResultSet execute() throws CouchbaseLiteException {
        return super.execute();
    }

    @Override // com.couchbase.lite.AbstractQuery, com.couchbase.lite.Query
    public /* bridge */ /* synthetic */ String explain() throws CouchbaseLiteException {
        return super.explain();
    }

    @Override // com.couchbase.lite.AbstractQuery, com.couchbase.lite.Query
    public /* bridge */ /* synthetic */ Parameters getParameters() {
        return super.getParameters();
    }

    @Override // com.couchbase.lite.GroupByRouter
    public GroupBy groupBy(Expression... expressionArr) {
        Preconditions.assertNotNull(expressionArr, "expressions");
        return new GroupBy(this, Arrays.asList(expressionArr));
    }

    @Override // com.couchbase.lite.JoinRouter
    public Joins join(Join... joinArr) {
        Preconditions.assertNotNull(joinArr, "joins");
        return new Joins(this, Arrays.asList(joinArr));
    }

    @Override // com.couchbase.lite.LimitRouter
    public Limit limit(Expression expression) {
        return limit(expression, null);
    }

    @Override // com.couchbase.lite.OrderByRouter
    public OrderBy orderBy(Ordering... orderingArr) {
        Preconditions.assertNotNull(orderingArr, "orderings");
        return new OrderBy(this, Arrays.asList(orderingArr));
    }

    @Override // com.couchbase.lite.AbstractQuery, com.couchbase.lite.Query
    @Deprecated
    public /* bridge */ /* synthetic */ void removeChangeListener(ListenerToken listenerToken) {
        super.removeChangeListener(listenerToken);
    }

    @Override // com.couchbase.lite.AbstractQuery, com.couchbase.lite.Query
    public /* bridge */ /* synthetic */ void setParameters(Parameters parameters) throws CouchbaseLiteException {
        super.setParameters(parameters);
    }

    @Override // com.couchbase.lite.BuilderQuery
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.couchbase.lite.WhereRouter
    public Where where(Expression expression) {
        Preconditions.assertNotNull(expression, "expression");
        return new Where(this, expression);
    }

    @Override // com.couchbase.lite.AbstractQuery, com.couchbase.lite.Query
    public /* bridge */ /* synthetic */ ListenerToken addChangeListener(Executor executor, QueryChangeListener queryChangeListener) {
        return super.addChangeListener(executor, queryChangeListener);
    }

    @Override // com.couchbase.lite.LimitRouter
    public Limit limit(Expression expression, Expression expression2) {
        Preconditions.assertNotNull(expression, "limit");
        return new Limit(this, expression, expression2);
    }
}
