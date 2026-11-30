package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.GsonUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0081\b\u0018\u0000 \u0019*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\r\u001a\u00020\u0004J\u0006\u0010\u000e\u001a\u00020\u0004J\t\u0010\u000f\u001a\u00020\u0004HÆ\u0003J\u000e\u0010\u0010\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0005\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/disney/id/android/model/GraphQuery;", "T", C4Constants.LogDomain.DEFAULT, "query", C4Constants.LogDomain.DEFAULT, "variables", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "getQuery", "()Ljava/lang/String;", "getVariables", "()Ljava/lang/Object;", "Ljava/lang/Object;", "queryURLFormatted", "variablesURLFormatted", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/disney/id/android/model/GraphQuery;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final /* data */ class GraphQuery<T> {
    public static final int $stable = 0;

    @NotNull
    public static final String INPUT = "$input";

    @SerializedName("query")
    @NotNull
    private final String query;

    @SerializedName("variables")
    private final T variables;

    public GraphQuery(@NotNull String str, T t) {
        Intrinsics.checkNotNullParameter(str, "query");
        this.query = str;
        this.variables = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GraphQuery copy$default(GraphQuery graphQuery, String str, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = graphQuery.query;
        }
        if ((i & 2) != 0) {
            obj = graphQuery.variables;
        }
        return graphQuery.copy(str, obj);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuery() {
        return this.query;
    }

    public final T component2() {
        return this.variables;
    }

    @NotNull
    public final GraphQuery<T> copy(@NotNull String query, T variables) {
        Intrinsics.checkNotNullParameter(query, "query");
        return new GraphQuery<>(query, variables);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GraphQuery)) {
            return false;
        }
        GraphQuery graphQuery = (GraphQuery) other;
        return Intrinsics.areEqual(this.query, graphQuery.query) && Intrinsics.areEqual(this.variables, graphQuery.variables);
    }

    @NotNull
    public final String getQuery() {
        return this.query;
    }

    public final T getVariables() {
        return this.variables;
    }

    public int hashCode() {
        int iHashCode = this.query.hashCode() * 31;
        T t = this.variables;
        return iHashCode + (t == null ? 0 : t.hashCode());
    }

    @NotNull
    public final String queryURLFormatted() {
        return StringsKt.replaceFirst$default(StringsKt.replace$default(StringsKt.replace$default(this.query, " ", C4Constants.LogDomain.DEFAULT, false, 4, (Object) null), "\n", ",", false, 4, (Object) null), "query", "query ", false, 4, (Object) null);
    }

    @NotNull
    public String toString() {
        return "GraphQuery(query=" + this.query + ", variables=" + this.variables + ")";
    }

    @NotNull
    public final String variablesURLFormatted() {
        Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
        T t = this.variables;
        String json = gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.toJson(t) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, t);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
