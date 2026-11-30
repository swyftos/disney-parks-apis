package com.couchbase.lite;

import com.couchbase.lite.internal.utils.JSONUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Instrumented
public abstract class Index extends AbstractIndex {
    Index() {
    }

    @Override // com.couchbase.lite.AbstractIndex
    String getIndexSpec() throws CouchbaseLiteException {
        try {
            JSONArray json = JSONUtils.toJSON((List<?>) getJson());
            return json == null ? json.toString() : JSONArrayInstrumentation.toString(json);
        } catch (JSONException e) {
            throw new CouchbaseLiteException("Error encoding JSON", e);
        }
    }

    abstract List<Object> getJson();
}
