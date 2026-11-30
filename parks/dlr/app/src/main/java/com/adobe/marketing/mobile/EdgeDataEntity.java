package com.adobe.marketing.mobile;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Collections;
import java.util.Date;
import java.util.Map;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Instrumented
final class EdgeDataEntity {
    private final Event a;
    private final Map<String, Object> b;
    private final Map<String, Object> c;

    EdgeDataEntity(Event event, Map<String, Object> map, Map<String, Object> map2) {
        if (event == null) {
            throw new IllegalArgumentException();
        }
        this.a = event;
        this.b = map == null ? Collections.EMPTY_MAP : Utils.b(map);
        this.c = map2 == null ? Collections.EMPTY_MAP : Utils.b(map2);
    }

    @Nullable
    static EdgeDataEntity a(@NotNull ld.d dVar) {
        String strA = dVar.a();
        if (strA != null && !strA.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(strA);
                Map<String, Object> mapE = jSONObject.has("configuration") ? ae.g.e(jSONObject.getJSONObject("configuration")) : null;
                Map<String, Object> mapE2 = jSONObject.has("identityMap") ? ae.g.e(jSONObject.getJSONObject("identityMap")) : null;
                JSONObject jSONObject2 = jSONObject.getJSONObject(TextModalViewModel.CODE_POINT_EVENT);
                return new EdgeDataEntity(EventCoder.a(jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2)), mapE, mapE2);
            } catch (IllegalArgumentException | JSONException e) {
                t.a("Edge", "EdgeDataEntity", "Failed to deserialize DataEntity to EdgeDataEntity: " + e.getLocalizedMessage(), new Object[0]);
            }
        }
        return null;
    }

    Map<String, Object> b() {
        return Collections.unmodifiableMap(this.b);
    }

    Event c() {
        return this.a;
    }

    Map<String, Object> d() {
        return Collections.unmodifiableMap(this.c);
    }

    @Nullable
    ld.d e() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TextModalViewModel.CODE_POINT_EVENT, new JSONObject(EventCoder.b(this.a)));
            jSONObject.put("configuration", new JSONObject(this.b));
            jSONObject.put("identityMap", new JSONObject(this.c));
            return new ld.d(this.a.x(), new Date(this.a.u()), JSONObjectInstrumentation.toString(jSONObject));
        } catch (JSONException e) {
            t.a("Edge", "EdgeDataEntity", "Failed to serialize EdgeDataEntity to DataEntity: " + e.getLocalizedMessage(), new Object[0]);
            return null;
        }
    }

    EdgeDataEntity(Event event) {
        this(event, null, null);
    }
}
