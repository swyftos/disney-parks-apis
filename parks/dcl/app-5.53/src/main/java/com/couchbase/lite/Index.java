package com.couchbase.lite;

import com.couchbase.lite.internal.utils.JSONUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public abstract class Index extends AbstractIndex {
    abstract List<Object> getJson();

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
}
